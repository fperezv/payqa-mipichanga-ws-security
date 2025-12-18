package pe.com.mipichanga.security.api.facade

import pe.com.mipichanga.security.domain.rr.request.mail.SendMailRequest

interface MailFacade {

    fun sendToUser(request: SendMailRequest)

}