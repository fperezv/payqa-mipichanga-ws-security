package pe.com.mipichanga.security.domain.rr.request.user.assembler

import dev.payqa.scaffolding.apicrud.data.exceptions.ValidationException
import dev.payqa.scaffolding.utils.security.EncryptUtils
import pe.com.mipichanga.security.domain.models.UserModel
import pe.com.mipichanga.security.domain.rr.request.user.UserRegisterRequest

object UserRegisterRequestAssembler {

    @JvmStatic
    fun toModel(request: UserRegisterRequest, encryptUtils: EncryptUtils): UserModel {
        ValidationException.checkNotEmpty(request.password, UserRegisterRequest.Fields.password)
        ValidationException.checkNotEmpty(request.name, UserRegisterRequest.Fields.name)
        ValidationException.checkNotEmpty(request.email, UserRegisterRequest.Fields.email)
        ValidationException.checkNotEmpty(request.mobilePhone, UserRegisterRequest.Fields.mobilePhone)
        ValidationException.checkNotNull(request.isCustomer, UserRegisterRequest.Fields.isCustomer)

        if (!request.isCustomer) {
            ValidationException.checkNotNull(request.roles, UserRegisterRequest.Fields.roles)
            ValidationException.checkTrue(request.roles!!.isNotEmpty(), UserRegisterRequest.Fields.roles)
        }

        return UserModel(
            email = request.email!!,
            password = encryptUtils.encrypt(request.password!!),
            name = request.name!!,
            mobilePhone = request.mobilePhone!!,
            documentType = request.documentType,
            documentNumber = request.documentNumber?.takeIf { it.trim().isNotEmpty() }
        )
    }

    @JvmStatic
    fun fromModel(user: UserModel, isCustomer: Boolean = false): UserRegisterRequest {
        return UserRegisterRequest(
            password = user.password,
            email = user.email,
            name = user.name,
            mobilePhone = user.mobilePhone,
            documentType = user.documentType,
            documentNumber = user.documentNumber,
            isCustomer = isCustomer
        )
    }

}