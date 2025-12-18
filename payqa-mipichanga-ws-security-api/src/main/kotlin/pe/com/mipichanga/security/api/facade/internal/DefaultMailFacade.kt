package pe.com.mipichanga.security.api.facade.internal

import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service
import pe.com.mipichanga.security.api.facade.MailFacade
import pe.com.mipichanga.security.domain.rr.request.mail.SendMailRequest
import pe.com.mipichanga.security.domain.rr.request.mail.assembler.SendMailRequestAssembler
import pe.com.mipichanga.security.service.UserService
import pe.com.mipichanga.security.service.mail.MailService

@Service
open class DefaultMailFacade(
    private val mailService: MailService,
    private val userService: UserService
) : MailFacade {

    companion object {
        private val log = LoggerFactory.getLogger(MailFacade::class.java.simpleName)
    }

    override fun sendToUser(request: SendMailRequest) {
        log.info("Method sendMailToUser in MailFacade. [request=$request]")

        // Check if request is valid
        SendMailRequestAssembler.check(request)

        // Getting email from request or database according if email is null or not
        val email: String = request.email ?: userService.findById(request.userId!!).email

        mailService.send(
            email,
            request.subject ?: "[Mi Pichanga]",
            request.content!!
        )
    }

}