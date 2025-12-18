package pe.com.mipichanga.security.domain.rr.request.mail.assembler

import dev.payqa.scaffolding.apicrud.data.exceptions.ValidationException
import pe.com.mipichanga.security.domain.rr.request.mail.SendMailRequest

object SendMailRequestAssembler {

    @JvmStatic
    fun check(request: SendMailRequest) {
        ValidationException.checkFalse(
            request.email == null && request.userId == null,
            "[email] or [userId] must be entered"
        )
        ValidationException.checkNotEmpty(request.content, SendMailRequest.Fields.content)

    }

}