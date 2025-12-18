package pe.com.mipichanga.security.domain.rr.request.notification

data class SendNotificationRequest(

    var userId: Int? = null,
    var type: String? = null,
    var title: String? = null,
    var content: String? = null

) {

    object Fields {
        const val userId = "userId"
        const val type = "type"
        const val title = "title"
        const val content = "content"
    }

}