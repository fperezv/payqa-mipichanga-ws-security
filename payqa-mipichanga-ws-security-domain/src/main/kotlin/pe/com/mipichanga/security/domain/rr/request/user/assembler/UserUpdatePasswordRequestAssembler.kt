package pe.com.mipichanga.security.domain.rr.request.user.assembler

import dev.payqa.scaffolding.apicrud.data.exceptions.ValidationException
import pe.com.mipichanga.security.domain.rr.request.user.UserUpdatePasswordRequest

object UserUpdatePasswordRequestAssembler {

    @JvmStatic
    fun toNewPassword(request: UserUpdatePasswordRequest): String {
        ValidationException.checkNotEmpty(request.newPassword, UserUpdatePasswordRequest.Fields.newPassword)
        return request.newPassword!!
    }

}