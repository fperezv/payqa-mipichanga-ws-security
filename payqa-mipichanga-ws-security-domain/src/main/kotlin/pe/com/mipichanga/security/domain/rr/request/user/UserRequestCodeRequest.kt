package pe.com.mipichanga.security.domain.rr.request.user

data class UserRequestCodeRequest(

    var userId: Int? = null

) {

    object Fields {
        const val userId = "userId"
    }

}