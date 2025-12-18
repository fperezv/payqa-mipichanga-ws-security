package pe.com.mipichanga.security.domain.rr.request.user.assembler

import dev.payqa.scaffolding.apicrud.data.exceptions.ValidationException
import pe.com.mipichanga.security.domain.rr.request.user.UserLoginAPPRequest

object UserLoginAsCustomerRequestAssembler {

    @JvmStatic
    fun toEmail(request: UserLoginAPPRequest): String {
        ValidationException.checkNotEmpty(request.email, UserLoginAPPRequest.Fields.email)
        return request.email!!
    }

    @JvmStatic
    fun toPassword(request: UserLoginAPPRequest): String {
        ValidationException.checkNotEmpty(request.password, UserLoginAPPRequest.Fields.password)
        return request.password!!
    }

}