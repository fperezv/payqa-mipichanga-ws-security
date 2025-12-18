package pe.com.mipichanga.security.service.internal

import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service
import dev.payqa.scaffolding.apicrud.data.enums.DataErrorEnum
import dev.payqa.scaffolding.apicrud.data.exceptions.DataException
import dev.payqa.scaffolding.apicrud.design.models.Page
import dev.payqa.scaffolding.apicrud.design.rest.rr.request.PaginateRequest
import pe.com.mipichanga.security.domain.common.properties.MessagesProperties
import pe.com.mipichanga.security.domain.models.UserModel
import pe.com.mipichanga.security.infrastructure.persistence.jpa.mapper.UserModelMapper
import pe.com.mipichanga.security.infrastructure.persistence.jpa.repositories.UserJpaRepository
import pe.com.mipichanga.security.service.UserService

@Service
open class DefaultUserService(
    private val userRepository: UserJpaRepository
) : UserService {

    companion object {
        private val log = LoggerFactory.getLogger(UserService::class.java)
    }

    override fun loginAsUser(identifier: String, password: String): UserModel =
        userRepository.findByEmailAndPassword(identifier, password)
            .orElseThrow {
                throw DataException(
                    DataErrorEnum.INVALID_DATA,
                    MessagesProperties.userLoginInvalidCredentials
                )
            }
            .let { UserModelMapper.inverseMap(it) }

    override fun loginAsCustomer(email: String, password: String): UserModel =
        userRepository.findByEmailAndPassword(email, password)
            .orElseThrow { throw DataException(DataErrorEnum.INVALID_DATA, MessagesProperties.userLoginInvalidCredentials) }
            .let {
                when {
                    !userRepository.isCustomer(it.id) -> {
                        log.info("[loginAsCustomer] user is not a customer to [email=$email, password=$password]")
                        throw DataException(DataErrorEnum.INVALID_DATA, MessagesProperties.userLoginInvalidCredentials)
                    }
                    !it.isValid -> {
                        log.info("[loginAsCustomer] user is invalid to [email=$email, password=$password]")
                        throw DataException(DataErrorEnum.INVALID_DATA, MessagesProperties.userLoginInvalidCredentials)
                    }
                    !it.active -> {
                        log.info("[loginAsCustomer] user is inactive to [email=$email, password=$password]")
                        throw DataException(DataErrorEnum.INVALID_DATA, MessagesProperties.userLoginInvalidCredentials)
                    }
                    else -> UserModelMapper.inverseMap(it)
                }
            }

    override fun paginate(request: PaginateRequest<UserModel>): Page<UserModel> =
        userRepository.paginate(
            request.forRepository(UserModel::class.java),
            request.sortDirection,
            request.sortColumn,
            request.filter
        ).toModel(UserModelMapper)

    override fun findById(id: Int): UserModel =
        userRepository.findById(id)
            .orElseThrow { throw DataException(DataErrorEnum.NOT_FOUND, MessagesProperties.userFindByIdNotFound(id)) }
            .let { UserModelMapper.inverseMap(it) }

    override fun findByEmail(email: String): UserModel =
        userRepository.findByEmail(email)
            .orElseThrow {
                throw DataException(
                    DataErrorEnum.NOT_FOUND,
                    MessagesProperties.userFindByEmailNotFound(email)
                )
            }
            .let { UserModelMapper.inverseMap(it) }

    override fun findBySocialId(socialId: String): UserModel =
        userRepository.findBySocialId(socialId)
            .orElseThrow {
                throw DataException(
                    DataErrorEnum.NOT_FOUND,
                    MessagesProperties.userFindBySocialIdNotFound(socialId)
                )
            }
            .let { UserModelMapper.inverseMap(it) }

    override fun register(user: UserModel, isFromCustomerMicroService: Boolean, isAlsoCustomer: Boolean): UserModel {
        var userRegistered: UserModel? = null

        if (isFromCustomerMicroService) {
            userRegistered = with(userRepository.findByEmail(user.email)) {
                if (isPresent) {
                    val userFound = get()
                    if (!userRepository.isCustomer(userFound.id))
                        UserModelMapper.inverseMap(userFound)
                    else null
                } else null
            }
        }

        if (userRegistered == null) {
            if (userRepository.existsByEmail(user.email))
                throw DataException(DataErrorEnum.INVALID_OPERATION, MessagesProperties.userSaveExistsEmail(user.email))
            with(
                userRepository.saveAndFlush(
                    UserModelMapper.map(user)
                )
            ) {
                userRegistered = UserModelMapper.inverseMap(this)
                if (isAlsoCustomer) {
                    userRepository.registerAsCustomer(this)
                }
            }
        }

        return userRegistered!!
    }

    override fun update(user: UserModel): UserModel {
        if (!userRepository.existsById(user.id))
            throw DataException(DataErrorEnum.NOT_FOUND, MessagesProperties.userFindByIdNotFound(user.id))
        if (userRepository.existsByEmailAndIdIsNot(user.email, user.id))
            throw DataException(DataErrorEnum.INVALID_OPERATION, MessagesProperties.userSaveExistsEmail(user.email))
        return UserModelMapper.inverseMap(
            userRepository.saveAndFlush(
                UserModelMapper.map(user)
            )
        )
    }

    override fun checkPassword(id: Int, password: String): Boolean {
        TODO("Not yet implemented")
    }

    override fun changePassword(id: Int, password: String) {
        if (!userRepository.existsById(id))
            throw DataException(DataErrorEnum.NOT_FOUND, MessagesProperties.userFindByIdNotFound(id))
        if (userRepository.updatePassword(id, password) != 1)
            throw DataException(DataErrorEnum.INVALID_OPERATION, MessagesProperties.userChangePasswordUnexpectedError)
    }

    override fun setFirebaseToken(id: Int, firebaseToken: String) {
        if (!userRepository.existsById(id))
            throw DataException(DataErrorEnum.NOT_FOUND, MessagesProperties.userFindByIdNotFound(id))
        if (userRepository.updateFirebaseToken(id, firebaseToken) != 1)
            throw DataException(
                DataErrorEnum.INVALID_OPERATION,
                MessagesProperties.userUpdateFirebaseTokenUnexpectedError
            )
    }

    override fun validate(id: Int) {
        if (userRepository.validate(id) != 1)
            throw DataException(DataErrorEnum.INVALID_OPERATION, MessagesProperties.userValidateUnexpectedError)
    }

    override fun enable(id: Int) {
        if (!userRepository.existsById(id))
            throw DataException(DataErrorEnum.NOT_FOUND, MessagesProperties.userFindByIdNotFound(id))
        if (userRepository.enable(id) != 1)
            throw DataException(DataErrorEnum.INVALID_OPERATION, MessagesProperties.userEnableUnexpectedError)

    }

    override fun disable(id: Int) {
        if (!userRepository.existsById(id))
            throw DataException(DataErrorEnum.NOT_FOUND, MessagesProperties.userFindByIdNotFound(id))
        if (userRepository.disable(id) != 1)
            throw DataException(DataErrorEnum.INVALID_OPERATION, MessagesProperties.userDisableUnexpectedError)
    }

    override fun delete(id: Int) {
        if (!userRepository.existsById(id))
            throw DataException(DataErrorEnum.NOT_FOUND, MessagesProperties.userFindByIdNotFound(id))
        userRepository.delete(id)
    }

}