package pe.com.mipichanga.security.domain.rr.request.user

data class UserRequestPasswordRequest(

    var email: String? = null

) {

    object Fields {
        const val email = "email"
    }

}