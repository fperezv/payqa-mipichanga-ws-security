package pe.com.mipichanga.security.service.mail

import pe.com.mipichanga.security.service.mail.enums.MailEnum

interface MailService {

    fun send(email: String, subject: String, content: String, from: MailEnum = MailEnum.NO_REPLY)

    fun sendAuthorizerCode(email: String, code: String)

    fun sendWelcomeMessage(email: String, customer: String)

}