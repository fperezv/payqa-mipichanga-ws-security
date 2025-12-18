package pe.com.mipichanga.security.api.rest

import dev.payqa.scaffolding.apicrud.design.models.Page
import dev.payqa.scaffolding.apicrud.design.rest.rr.request.PaginateRequest
import dev.payqa.scaffolding.apicrud.design.rest.rr.response.spring.ResponseEntityAccepted
import dev.payqa.scaffolding.apicrud.design.rest.rr.response.spring.ResponseEntityCreated
import dev.payqa.scaffolding.apicrud.design.rest.rr.response.spring.ResponseEntityNoContent
import org.slf4j.LoggerFactory
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import pe.com.mipichanga.security.api.facade.UserFacade
import pe.com.mipichanga.security.domain.models.UserModel
import pe.com.mipichanga.security.domain.rr.request.user.*
import pe.com.mipichanga.security.domain.rr.response.user.UserLoginSocialResponse

@RestController
@RequestMapping("/api-user")
open class UserController(
    private val userFacade: UserFacade
) {

    companion object {
        private val log = LoggerFactory.getLogger(UserController::class.java.simpleName)
    }

    @PostMapping("/login/cms")
    fun loginCMS(@RequestBody request: UserLoginCMSRequest): ResponseEntity<UserModel> {
        log.info("Method loginCMS in UserController. [request=$request]")
        val user = userFacade.loginCMS(request)
        log.info("Method loginCMS in UserController. [response=$user]")
        return ResponseEntity.ok(user)
    }

    @PostMapping("/login/app")
    fun loginAPP(@RequestBody request: UserLoginAPPRequest): ResponseEntity<UserModel> {
        log.info("Method loginAPP in UserController. [request=$request]")
        val user = userFacade.loginAPP(request)
        log.info("Method loginAPP in UserController. [response=$user]")
        return ResponseEntity.ok(user)
    }

    @PostMapping("/login/social/{social-network}")
    fun loginSocial(
        @PathVariable("social-network") socialNetwork: String,
        @RequestBody request: UserLoginSocialRequest
    ): ResponseEntity<UserLoginSocialResponse> {
        request.social = socialNetwork
        log.info("Method loginSocial in UserController. [request=$request]")
        val user = userFacade.loginSocial(request)
        log.info("Method loginSocial in UserController. [response=$user]")
        return ResponseEntity.ok(user)
    }

    @PostMapping("/paginate")
    fun paginate(@RequestBody request: PaginateRequest<UserModel>): ResponseEntity<Page<UserModel>> {
        log.info("Method paginate in UserController. [request=$request]")
        val page = userFacade.paginate(request)
        log.info("Method paginate in UserController. [response=$page]")
        return ResponseEntity.ok(page)
    }

    @GetMapping("/{id}")
    fun findById(@PathVariable id: Int): ResponseEntity<UserModel> {
        log.info("Method findById in UserController. [id=$id]")
        val user = userFacade.findById(id)
        log.info("Method findById in UserController. [response=$user]")
        return ResponseEntity.ok(user)
    }

    @PostMapping
    fun register(@RequestBody request: UserRegisterRequest): ResponseEntity<UserModel> {
        log.info("Method register in UserController. [request=$request]")
        val user = userFacade.register(request)
        log.info("Method register in UserController. [response=$user]")
        return ResponseEntity.ok(user)
    }

    @PostMapping("/location")
    fun registerLocation(@RequestBody request: UserLocationTrackRequest): ResponseEntityAccepted {
        log.info("[registerLocation] init. [request=$request]")
        userFacade.registerLocation(request)
        log.info("[registerLocation] end.")
        return ResponseEntityAccepted.build();
    }

    @PutMapping
    fun update(@RequestBody request: UserUpdateRequest): ResponseEntity<UserModel> {
        log.info("Method update in UserController. [request=$request]")
        val user = userFacade.update(request)
        log.info("Method update in UserController. [response=$user]")
        return ResponseEntity.ok(user)
    }

    @PatchMapping("/{id}/password")
    fun updatePassword(
        @PathVariable(name = "id") userId: Int,
        @RequestBody request: UserUpdatePasswordRequest
    ): ResponseEntityAccepted {
        log.info("Method changePassword in UserController. [request=$request]")
        userFacade.updatePassword(userId, request)
        log.info("Method changePassword in UserController. [OK]")
        return ResponseEntityAccepted.build()
    }

    @PatchMapping("/{id}/firebase/token/{token}")
    fun updateFirebaseToken(
        @PathVariable(name = "id") userId: Int,
        @PathVariable token: String
    ): ResponseEntityAccepted {
        log.info("Method updateFirebaseToken in UserController. [token=$token]")
        userFacade.updateFirebaseToken(userId, token)
        log.info("Method updateFirebaseToken in UserController. [OK]")
        return ResponseEntityAccepted.build()
    }

    @PostMapping("/{id}/check/code/{code}")
    fun check(
        @PathVariable code: String,
        @PathVariable(name = "id") userId: Int
    ): ResponseEntityAccepted {
        log.info("Method checkAuthorizerCode in UserController. [code=$code, userId=$userId]")
        userFacade.check(code, userId)
        log.info("Method checkAuthorizerCode in UserController. [OK]")
        return ResponseEntityAccepted.build()
    }

    @PatchMapping("/{id}/validate/code/{code}")
    fun validate(
        @PathVariable code: String,
        @PathVariable(name = "id") userId: Int
    ): ResponseEntityAccepted {
        log.info("Method validate in UserController. [code=$code, $userId=$userId]")
        userFacade.validate(code, userId)
        log.info("Method validate in UserController. [OK]")
        return ResponseEntityAccepted.build()
    }

    @PostMapping("/{id}/welcome")
    fun welcome(
        @PathVariable(name = "id") userId: Int
    ): ResponseEntityAccepted {
        log.info("Method welcome in UserController. [userId=$userId]")
        userFacade.welcome(userId)
        log.info("Method welcome in UserController. [OK]")
        return ResponseEntityAccepted.build()
    }

    @PostMapping("/{id}/request/code")
    fun requestCode(
        @PathVariable(name = "id") userId: Int
    ): ResponseEntityAccepted {
        log.info("Method requestCode in UserController. [userId=$userId]")
        userFacade.requestCode(userId)
        log.info("Method requestCode in UserController. [OK]")
        return ResponseEntityAccepted.build()
    }

    @PostMapping("/email/{email}/request/password")
    fun requestPassword(
        @PathVariable email: String
    ): ResponseEntity<UserModel> {
        log.info("Method requestPassword in UserController. [email=$email]")
        val user = userFacade.requestPassword(email)
        log.info("Method requestPassword in UserController. [user=$user]")
        return ResponseEntity.accepted().body(user)
    }

    @PatchMapping("/{id}/disable")
    fun disable(@PathVariable id: Int): ResponseEntityAccepted {
        log.info("Method disable in UserController. [id=$id]")
        userFacade.disable(id)
        log.info("Method disable in UserController. [OK]")
        return ResponseEntityAccepted.build();
    }

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Int): ResponseEntityNoContent {
        log.info("Method delete in UserController. [id=$id]")
        userFacade.delete(id)
        log.info("Method delete in UserController. [OK]")
        return ResponseEntityNoContent.build()
    }

}