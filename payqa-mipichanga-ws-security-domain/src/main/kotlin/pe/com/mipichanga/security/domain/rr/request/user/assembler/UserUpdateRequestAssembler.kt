package pe.com.mipichanga.security.domain.rr.request.user.assembler

import dev.payqa.scaffolding.apicrud.data.exceptions.ValidationException
import pe.com.mipichanga.security.domain.models.UserModel
import pe.com.mipichanga.security.domain.rr.request.user.UserRegisterRequest
import pe.com.mipichanga.security.domain.rr.request.user.UserUpdateRequest

object UserUpdateRequestAssembler {

    @JvmStatic
    fun toModel(request: UserUpdateRequest): UserModel {
        ValidationException.checkNotNull(request.id, UserUpdateRequest.Fields.id)
        ValidationException.checkNotEmpty(request.name, UserUpdateRequest.Fields.name)
        ValidationException.checkNotEmpty(request.email, UserUpdateRequest.Fields.email)
        ValidationException.checkNotEmpty(request.mobilePhone, UserRegisterRequest.Fields.mobilePhone)

        if (!request.isCustomer) {
            ValidationException.checkNotNull(request.roles, UserUpdateRequest.Fields.roles)
            ValidationException.checkTrue(request.roles!!.isNotEmpty(), UserRegisterRequest.Fields.roles)
        }

        return UserModel(
            id = request.id!!,
            name = request.name!!,
            email = request.email!!,
            mobilePhone = request.mobilePhone!!,
            documentType = request.documentType,
            documentNumber = request.documentNumber?.takeIf { it.trim().isNotEmpty() }
        )
    }

    @JvmStatic
    fun fromModel(user: UserModel, isCustomer: Boolean = false): UserUpdateRequest {
        return UserUpdateRequest(
            id = user.id,
            email = user.email,
            name = user.name,
            mobilePhone = user.mobilePhone,
            documentType = user.documentType,
            documentNumber = user.documentNumber,
            isCustomer = isCustomer
        )
    }

}