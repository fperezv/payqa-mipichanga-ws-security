package pe.com.mipichanga.security.domain.rr.request.user.assembler

import dev.payqa.scaffolding.apicrud.data.exceptions.ValidationException
import pe.com.mipichanga.security.domain.rr.request.user.UserLoginCMSRequest

object UserLoginRequestAssembler {

    @JvmStatic
    fun toIdentifier(request: UserLoginCMSRequest): String {
        ValidationException.checkNotEmpty(request.identifier, UserLoginCMSRequest.Fields.identifier)
        return request.identifier!!
    }

    @JvmStatic
    fun toPassword(request: UserLoginCMSRequest): String {
        ValidationException.checkNotEmpty(request.password, UserLoginCMSRequest.Fields.password)
        return request.password!!
    }

}