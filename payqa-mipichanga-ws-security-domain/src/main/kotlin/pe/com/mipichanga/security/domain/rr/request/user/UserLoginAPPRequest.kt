package pe.com.mipichanga.security.domain.rr.request.user

data class UserLoginAPPRequest(

    var email: String? = null,
    var password: String? = null

) {

    object Fields {
        const val email = "email"
        const val password = "password"
    }

}