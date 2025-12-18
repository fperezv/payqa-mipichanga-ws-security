package pe.com.mipichanga.security.api.rest

import org.slf4j.LoggerFactory
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import dev.payqa.scaffolding.apicrud.design.rest.rr.response.spring.ResponseEntityAccepted
import pe.com.mipichanga.security.api.facade.MailFacade
import pe.com.mipichanga.security.domain.rr.request.mail.SendMailRequest

@RestController
@RequestMapping("/api-mail")
open class MailController(
    private val mailFacade: MailFacade
) {

    companion object {
        private val log = LoggerFactory.getLogger(MailController::class.java)
    }

    @PostMapping("/send")
    fun sendToUser(@RequestBody request: SendMailRequest): ResponseEntityAccepted {
        log.info("Method sendMailToUser in MailController. [request=$request]")
        mailFacade.sendToUser(request)
        log.info("Method sendMailToUser in MailController. [OK]")
        return ResponseEntityAccepted.build()
    }

}