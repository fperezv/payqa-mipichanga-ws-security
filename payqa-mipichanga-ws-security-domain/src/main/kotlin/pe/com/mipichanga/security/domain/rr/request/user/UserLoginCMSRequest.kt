package pe.com.mipichanga.security.domain.rr.request.user

data class UserLoginCMSRequest(

    var identifier: String? = null,
    var password: String? = null

) {

    object Fields {
        const val identifier = "identifier"
        const val password = "password"
    }

}