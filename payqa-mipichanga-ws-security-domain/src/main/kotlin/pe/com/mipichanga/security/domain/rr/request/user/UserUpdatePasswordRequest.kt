package pe.com.mipichanga.security.domain.rr.request.user

data class UserUpdatePasswordRequest(

    var newPassword: String? = null

) {

    object Fields {
        const val newPassword = "newPassword"
    }

}