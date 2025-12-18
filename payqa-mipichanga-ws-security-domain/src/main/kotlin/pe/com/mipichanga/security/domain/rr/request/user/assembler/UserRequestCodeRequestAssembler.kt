package pe.com.mipichanga.security.domain.rr.request.user.assembler

import dev.payqa.scaffolding.apicrud.data.exceptions.ValidationException
import pe.com.mipichanga.security.domain.rr.request.user.UserRequestCodeRequest

object UserRequestCodeRequestAssembler {

    @JvmStatic
    fun toUserId(request: UserRequestCodeRequest): Int {
        ValidationException.checkNotNull(request.userId, UserRequestCodeRequest.Fields.userId)
        return request.userId!!
    }

}