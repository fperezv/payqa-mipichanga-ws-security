package pe.com.mipichanga.security.domain.rr.request.user.assembler

import dev.payqa.scaffolding.apicrud.data.exceptions.ValidationException
import dev.payqa.scaffolding.utils.common.FunctionUtils
import pe.com.mipichanga.security.domain.common.enums.SocialNetwork
import pe.com.mipichanga.security.domain.models.UserModel
import pe.com.mipichanga.security.domain.rr.request.user.UserLoginSocialRequest

object UserLoginSocialRequestAssembler {

    @JvmStatic
    fun toId(request: UserLoginSocialRequest): String {
        ValidationException.checkNotEmpty(request.id, UserLoginSocialRequest.Fields.id)
        return request.id!!
    }

    @JvmStatic
    fun toEmail(request: UserLoginSocialRequest): String {
        ValidationException.checkNotEmpty(request.email, UserLoginSocialRequest.Fields.email)
        return request.email!!
    }

    @JvmStatic
    fun toName(request: UserLoginSocialRequest): String {
        ValidationException.checkNotEmpty(request.name, UserLoginSocialRequest.Fields.name)
        return request.name!!
    }

    @JvmStatic
    fun toModel(request: UserLoginSocialRequest): UserModel {
        ValidationException.checkNotEmpty(request.id, UserLoginSocialRequest.Fields.id)
        ValidationException.checkNotEmpty(request.social, UserLoginSocialRequest.Fields.social)
        ValidationException.checkTrue(
            FunctionUtils.areIn(request.social!!, SocialNetwork.values().map { it.name }),
            "Red social inválida."
        )
        ValidationException.checkNotEmpty(request.email, UserLoginSocialRequest.Fields.email)
        ValidationException.checkNotEmpty(request.name, UserLoginSocialRequest.Fields.name)
        return UserModel(
            socialId = request.id!!,
            socialName = SocialNetwork.values().first { it.name == request.social }.code,
            email = request.email!!,
            name = request.name!!,
            isValid = true
        )
    }

}