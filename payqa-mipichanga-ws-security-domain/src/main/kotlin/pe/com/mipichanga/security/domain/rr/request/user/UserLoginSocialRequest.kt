package pe.com.mipichanga.security.domain.rr.request.user

data class UserLoginSocialRequest(

    var id: String? = null,
    var social: String? = null,
    var email: String? = null,
    var name: String? = null

) {

    object Fields {
        const val id = "id"
        const val social = "social"
        const val email = "email"
        const val name = "name"
    }

}