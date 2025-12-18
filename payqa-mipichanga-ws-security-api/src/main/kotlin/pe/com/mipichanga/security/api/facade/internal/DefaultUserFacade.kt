package pe.com.mipichanga.security.api.facade.internal

import dev.payqa.scaffolding.apicrud.data.enums.DataErrorEnum
import dev.payqa.scaffolding.apicrud.data.exceptions.DataException
import dev.payqa.scaffolding.apicrud.data.exceptions.ValidationException
import dev.payqa.scaffolding.apicrud.design.enums.AuthorizationTypeEnum
import dev.payqa.scaffolding.apicrud.design.exceptions.SoftlyException
import dev.payqa.scaffolding.apicrud.design.exceptions.UnauthorizedException
import dev.payqa.scaffolding.apicrud.design.models.Page
import dev.payqa.scaffolding.apicrud.design.rest.rr.request.PaginateRequest
import dev.payqa.scaffolding.utils.security.EncryptUtils
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import pe.com.mipichanga.security.api.facade.UserFacade
import pe.com.mipichanga.security.domain.common.enums.Role
import pe.com.mipichanga.security.domain.models.UserModel
import pe.com.mipichanga.security.domain.rr.request.user.*
import pe.com.mipichanga.security.domain.rr.request.user.assembler.*
import pe.com.mipichanga.security.domain.rr.response.user.UserLoginSocialResponse
import pe.com.mipichanga.security.service.AuthorizerCodeService
import pe.com.mipichanga.security.service.RoleService
import pe.com.mipichanga.security.service.TrackService
import pe.com.mipichanga.security.service.UserService
import pe.com.mipichanga.security.service.mail.MailService
import java.util.concurrent.Callable
import java.util.concurrent.Executors

@Service
class DefaultUserFacade(
    private val userService: UserService,
    private val roleService: RoleService,
    private val authorizerCodeService: AuthorizerCodeService,
    private val trackService: TrackService,
    private val mailService: MailService,
    private val encryptUtils: EncryptUtils
) : UserFacade {

    companion object {
        private val log = LoggerFactory.getLogger(UserFacade::class.java.simpleName)
    }

    override fun loginCMS(request: UserLoginCMSRequest): UserModel {
        log.info("Method login in UserFacade. [request=$request]")

        val user = userService.loginAsUser(
            UserLoginRequestAssembler.toIdentifier(request),
            encryptUtils.encrypt(UserLoginRequestAssembler.toPassword(request))
        )
        user.roles.addAll(roleService.listByUser(user.id).items)

        if (user.roles.find { !it.isForApp } == null) {
            throw UnauthorizedException(
                AuthorizationTypeEnum.FOR_PERMISSION,
                "El usuario no tiene rol asignado para el administrador de contenido."
            )
        }

        log.info("Method login in UserFacade. [user=$user]")

        return user
    }

    override fun loginAPP(request: UserLoginAPPRequest): UserModel {
        log.info("Method login in UserFacade. [request=$request]")

        val user = userService.loginAsCustomer(
            UserLoginAsCustomerRequestAssembler.toEmail(request),
            encryptUtils.encrypt(UserLoginAsCustomerRequestAssembler.toPassword(request))
        )
        user.roles.addAll(roleService.listByUser(user.id).items)

        if (user.roles.find { it.isForApp } == null) {
            throw UnauthorizedException(
                AuthorizationTypeEnum.FOR_PERMISSION,
                "El usuario no tiene rol asignado para la aplicación móvil."
            )
        }

        log.info("Method login in UserFacade. [user=$user]")

        return user
    }

    @Transactional
    override fun loginSocial(request: UserLoginSocialRequest): UserLoginSocialResponse {
        log.info("Method loginSocial in UserFacade. [request=$request]")

        val user: UserLoginSocialResponse =
            try {
                UserLoginSocialResponse(user = userService.findBySocialId(UserLoginSocialRequestAssembler.toId(request)))
            } catch (exception: DataException) {
                log.info("[loginSocial] user with social id ${request.id} cannot be found, it will be registered.")
                UserLoginSocialResponse(
                    // Register user with social network entered
                    user = with(
                        userService.register(
                            UserLoginSocialRequestAssembler.toModel(request),
                            isAlsoCustomer = true
                        )
                    ) {
                        // Assign role as subscriber
                        roleService.assignToUser(Role.SUBSCRIBER.id, id)
                        // Send welcome message to user
                        mailService.sendWelcomeMessage(email, name)
                        // Return user registered
                        this
                    }, firstTime = true
                )
            }

        log.info("Method loginSocial in UserFacade. [user=$user]")

        return user
    }

    @Transactional
    override fun requestCode(id: Int) {
        log.info("Method requestCode in UserFacade. [id=$id]")

        val user = userService.findById(id)

        val authorizerCode = authorizerCodeService.register(user.id)

        log.debug("[requestCode] Authorize code generated: $authorizerCode")

        mailService.sendAuthorizerCode(user.email, authorizerCode)
    }

    @Transactional
    override fun requestPassword(email: String): UserModel {
        log.info("Method requestPassword in UserFacade. [email=$email]")

        val user = userService.findByEmail(email)
        log.debug("[requestPassword] user found by email: $user")

        return if (user.socialId == null) {
            val authorizerCode = authorizerCodeService.register(user.id)
            log.debug("[requestPassword] Authorizer code generated: $authorizerCode")

            mailService.sendAuthorizerCode(user.email, authorizerCode)

            log.info("Method requestPassword in UserFacade. [user=$user]")

            user
        } else throw DataException(
            DataErrorEnum.INVALID_OPERATION,
            "Lo sentimos, no puedes recuperar tu clave si iniciaste sesión con una red social."
        )
    }

    override fun paginate(request: PaginateRequest<UserModel>): Page<UserModel> {
        log.info("Method paginate in UserFacade. [request=$request]")

        val page = userService.paginate(request)
        page.items.forEach { user -> user.roles.addAll(roleService.listByUser(user.id).items) }

        log.info("Method paginate in UserFacade. [page=$page]")

        return page
    }

    override fun findById(id: Int): UserModel {
        log.info("Method findById in UserFacade. [id=$id]")
        val user = userService.findById(id)
        user.roles.addAll(roleService.listByUser(user.id).items)
        log.info("Method findById in UserFacade. [user=$user]")
        return user
    }

    override fun findByEmail(email: String): UserModel {
        log.info("Method findByEmail in UserFacade. [email=$email]")
        val user = userService.findByEmail(email)
        user.roles.addAll(roleService.listByUser(user.id).items)
        log.info("Method findByEmail in UserFacade. [user=$user]")
        return user
    }

    @Transactional
    override fun register(request: UserRegisterRequest): UserModel {
        log.info("Method register in UserFacade. [request=$request]")

        val user = userService.register(
            UserRegisterRequestAssembler.toModel(request, encryptUtils),
            request.isCustomer
        )

        if (request.isCustomer) {
            roleService.assignToUser(
                Role.SUBSCRIBER.id,
                user.id
            )
        } else {
            this.registerRoles(request.roles, user.id)
        }

        /*
        // Moved to handle by customer api
        val authorizerCode = authorizerCodeService.register(user.id)

        log.info("[register] code generated $authorizerCode")

        mailService.sendAuthorizerCode(user.email, authorizerCode)
         */

        log.info("Method register in UserFacade. [user=$user]")

        return user
    }

    override fun registerLocation(request: UserLocationTrackRequest) {
        log.info("[registerLocation] init. [request=$request]")
        val locationTrackModel = UserLocationTrackRequestAssembler.toModel(request)
        Executors.newCachedThreadPool().submit(
            Callable { trackService.registerLocation(locationTrackModel) }
        )
    }

    @Transactional
    override fun update(request: UserUpdateRequest): UserModel {
        log.info("Method update in UserFacade. [request=$request]")

        val user = userService.update(UserUpdateRequestAssembler.toModel(request))

        if (!request.isCustomer) {
            roleService.listByUser(user.id).items
                .filter { !it.isForApp }
                .forEach { role ->
                    roleService.unAssignToUser(role.id, user.id)
                }
            this.registerRoles(request.roles, user.id)
        }

        log.info("Method update in UserFacade. [user=$user]")

        return user
    }

    @Transactional
    override fun updatePassword(id: Int, request: UserUpdatePasswordRequest) {
        log.info("Method updatePassword in UserFacade. [request=$request]")
        userService.changePassword(id, encryptUtils.encrypt(UserUpdatePasswordRequestAssembler.toNewPassword(request)))
    }

    @Transactional
    override fun updateFirebaseToken(id: Int, firebaseToken: String) {
        log.info("Method updateFirebaseToken in UserFacade. [firebaseToken=$firebaseToken]")
        userService.setFirebaseToken(id, firebaseToken)
    }

    override fun check(code: String, userId: Int) {
        log.info("Method checkAuthorizerCode in UserFacade. [code=$code, userId=$userId]")

        if (!authorizerCodeService.isValid(code, userId))
            throw SoftlyException(message = "El código $code es inválido")
    }

    @Transactional
    override fun validate(code: String, userId: Int) {
        log.info("Method validate in UserFacade. [code=$code, userId=$userId]")

        val user = userService.findById(userId)

        if (!authorizerCodeService.isValid(code, userId))
            throw ValidationException(message = "El código $code es inválido")

        // Set as valid user
        userService.validate(userId)
        // Send welcome message to user
        mailService.sendWelcomeMessage(user.email, user.name)
    }

    override fun welcome(userId: Int) {
        log.info("Method welcome in UserFacade. [userId=$userId]")
        with(userService.findById(userId)) {
            mailService.sendWelcomeMessage(email, name)
        }
    }

    @Transactional
    override fun disable(id: Int) {
        log.info("Method disable in UserFacade. [id=$id]")
        userService.disable(id)
    }

    @Transactional
    override fun delete(id: Int) {
        log.info("Method delete in UserFacade. [id=$id]")
        userService.delete(id)
    }

    private fun registerRoles(roles: List<UserRoleItemRequest>?, userId: Int) {
        roles?.let {
            it.forEach { roleItem ->
                roleService.assignToUser(
                    roleItem.roleId!!,
                    userId
                )
            }
        }
    }

}