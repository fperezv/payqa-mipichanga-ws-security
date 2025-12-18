package pe.com.mipichanga.security.domain.rr.request.user.assembler

import dev.payqa.scaffolding.apicrud.data.exceptions.ValidationException
import pe.com.mipichanga.security.domain.rr.request.user.UserRequestPasswordRequest

object UserRequestPasswordRequestAssembler {

    fun toEmail(request: UserRequestPasswordRequest): String {
        ValidationException.checkNotEmpty(request.email, UserRequestPasswordRequest.Fields.email)
        return request.email!!
    }

}