package pe.com.mipichanga.security.domain.rr.request.mail

data class SendMailRequest(

    var userId: Int? = null,
    var email: String? = null,
    var subject: String? = null,
    var content: String? = null

) {

    object Fields {
        const val userId = "userId"
        const val email = "email"
        const val subject = "subject"
        const val content = "content"
    }

}