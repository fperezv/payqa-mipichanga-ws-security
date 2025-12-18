package pe.com.mipichanga.security.service.mail.internal

import dev.payqa.scaffolding.utils.common.DateUtils
import org.springframework.mail.javamail.JavaMailSender
import org.springframework.stereotype.Service
import pe.com.mipichanga.security.service.mail.MailService
import pe.com.mipichanga.security.service.mail.enums.ContentSize
import pe.com.mipichanga.security.service.mail.enums.MailEnum
import javax.activation.DataHandler
import javax.mail.Message
import javax.mail.internet.InternetAddress
import javax.mail.internet.MimeBodyPart
import javax.mail.internet.MimeMultipart
import javax.mail.util.ByteArrayDataSource

@Service
open class DefaultMailService(
    private val mailSender: JavaMailSender
) : MailService {

    override fun send(email: String, subject: String, content: String, from: MailEnum) =
        this.sendMail(email, subject, "<p>$content</p>", from, ContentSize.NORMAL)

    override fun sendAuthorizerCode(email: String, code: String) =
        this.sendMail(
            email,
            "Código de activación de [Mi Pichanga]",
            "<p>\n" +
                    "   Para verificar tu identidad, ingresa el siguiente código en tu app [Mi Pichanga]:\n" +
                    "</p>\n" +
                    "<p>\n" +
                    "   <strong>$code</strong>\n" +
                    "</p>\n",
            MailEnum.VALIDATION,
            ContentSize.NORMAL
        )

    override fun sendWelcomeMessage(email: String, customer: String) =
        this.sendMail(
            email,
            "¡Te damos la bienvenida a [Mi Pichanga]!",
            "<p>\n" +
                    "   ¡Hola, <b>$customer</b>!\n" +
                    "</p>\n" +
                    "<p>\n" +
                    "En <b>[Mi Pichanga]</b> queremos darte la bienvenida a la revolución digital de las pichangas.\n" +
                    "</p>\n" +
                    "<p>Con <b>[Mi Pichanga]</b> podr&aacute;s:</p>\n" +
                    "<ul>\n" +
                    "   <li>Reservar tu cancha de fútbol favorita en el horario que prefieras, en la zona que escojas y para la cantidad de jugadores que tú elijas en menos de dos minutos.</li>\n" +
                    "   <li>Acceder a todos los detalles de una cancha antes de reservarla: ubicación y dirección, facilidades, calificación y comentarios de otros usuarios, entre otros.</li>\n" +
                    "   <li>Evitar el uso de efectivo: paga tu cancha en la misma app con cualquier medio de pago.</li>\n" +
                    "   <li>Olvidarte del tramitazo de hacer la «chancha» en la misma cancha: una semana reservas tú, la siguiente lo puede hacer tu pata.</li>\n" +
                    "   <li>Minimizar la interacción con terceras personas al no tener que reservar de manera presencial: dada la coyuntura, nunca está de más un poco de precaución adicional.</li>\n" +
                    "   <li>Recibir notificaciones de canchas disponibles a última hora a una tarifa con descuento.</li>\n" +
                    "   <li>Probar distintas canchas: si juegas en una cancha y no era lo que esperabas, ¡no importa! Reserva una cancha distinta la siguiente semana hasta que encuentres la ideal.</li>\n" +
                    "   <li>Tener la prioridad para reservar tu cancha ideal en el mismo horario la semana siguiente.</li>\n" +
                    "   <li>Configurar como favoritas tus canchas preferidas.</li>\n" +
                    "   <li>Calificar una cancha luego de haber jugado en ella y escribir un comentario acerca de tu experiencia.</li>\n" +
                    "   <li>Recibir recordatorios para que nunca olvides el horario en que has reservado tu cancha.</li>\n" +
                    "   <li>Acceder a un mapa en el que encontrarás todos nuestros complejos afiliados.</li>" +
                    "</ul>\n" +
                    "<p>\n" +
                    "   Pronto con <b>[Mi Pichanga]</b> también podrás:\n" +
                    "</p>\n" +
                    "<ul>\n" +
                    "   <li>Encontrar grupos pichangueros a los que les falte completar jugadores y encontrar jugadores que estén disponibles si es que algún pichanguero cancela a última hora.</li>" +
                    "   <li>Recibir descuentos de marcas deportivas afiliadas: bebidas rehidrantates, indumentaria y accesorios deportivos.</li>" +
                    "   <li>Reservar canchas de otros deportes.</li>" +
                    "   <li>Reservar tus canchas favoritas en otras ciudades.</li>" +
                    "</ul>\n" +
                    "<p>" +
                    "   ¡Gracias por confiar en nosotros y ser parte de la simplificación del proceso de reserva de nuestras pichangas!" +
                    "</p>" +
                    "<br/>\n" +
                    "<div style=\"text-align: right\">" +
                    "   El equipo de <b>[Mi Pichanga]</b>\n" +
                    "</div>" +
                    "<br/>\n" +
                    "<p>" +
                    "   © ${DateUtils.getCurrentYear()} <b>[Mi Pichanga]</b>. Todos los derechos reservados. Este correo automático te ha sido enviado debido a tu registro exitoso en nuestra app. Si deseas contactarte con nosotros, escribenos <a href=\"${MailEnum.CONTACT.mailTo}\">aquí</a>." +
                    "</p>",
            MailEnum.VALIDATION,
            ContentSize.LARGE
        )

    private fun sendMail(
        email: String,
        subject: String,
        content: String,
        from: MailEnum,
        contentSize: ContentSize
    ) {
        val mimeMessage = mailSender.createMimeMessage()

        val htmlFormat =
            "<html lang=\"es-ES\">\n" +
                    "<head>" +
                    "   <meta http-equiv=\"Content-Type\" content=\"text/html; charset=utf-8\" />" +
                    "   <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\" />" +
                    "</head>\n" +
                    "<style> body{ font-family: \"Arial\", sans-serif; } </style>\n" +
                    "<!--[if (gte mso 9)|(IE)]>\n" +
                    "   <style type=\"text/css\"> table { border-collapse: collapse; } </style>\n" +
                    "<![endif]-->\n" +
                    "<body yahoo style=\"background: #f8f8f8; Margin: 0; min-width: 100% !important; padding: 0;\">\n" +
                    "   <center style=\"table-layout: fixed; -webkit-text-size-adjust: 100%; -ms-text-size-adjust: 100%;\">\n" +
                    "       <div style=\"max-width: ${contentSize.width}px; padding: 50px 0 50px 0;\">\n" +
                    "           <table align=\"center\" cellpadding=\"0\" cellspacing=\"0\" style=\"border: 0 none; background: #fff; height: auto; width: 100%;\">\n" +
                    "               <tr>\n" +
                    "                   <td style=\"line-height: 0;\">\n" +
                    "                       <img src=\"cid:banner\" alt=\"\" style=\"margin: 0 !important; width: 100% !important; border: none; display: inline-block; height: auto; outline: none;\">\n" +
                    "                   </td>\n" +
                    "               </tr>\n" +
                    "               <tr>\n" +
                    "                   <td style=\"font-family: Arial, sans-serif; padding: 38px 38px; line-height: 1.5; font-size: 15px; color: #878787\">\n$content</td>\n" +
                    "               </tr>\n" +
                    "           </table>\n" +
                    "       </div>\n" +
                    "   </center>\n" +
                    "</body>\n" +
                    "</html>"

        mimeMessage.setFrom(InternetAddress(from.address, from.asName))
        mimeMessage.setRecipient(Message.RecipientType.TO, InternetAddress(email))
        mimeMessage.subject = subject

        val mimeMultipart = MimeMultipart()

        var bodyPart = MimeBodyPart()
        bodyPart.setContent(htmlFormat, "text/html;charset=utf-8")
        mimeMultipart.addBodyPart(bodyPart)

        bodyPart = MimeBodyPart()

        bodyPart.dataHandler = DataHandler(
            ByteArrayDataSource(
                this::class.java.classLoader
                    .getResourceAsStream("mail-banner.png"),
                "image/png"
            )
        )
        bodyPart.setHeader("Content-ID", "<banner>")
        mimeMultipart.addBodyPart(bodyPart)

        mimeMessage.setContent(mimeMultipart)

        mailSender.send(mimeMessage)
    }

}