package pe.com.mipichanga.security.domain.rr.request.user

data class UserRegisterRequest(

    var password: String? = null,
    var name: String? = null,
    var email: String? = null,
    var mobilePhone: String? = null,
    var documentType: Int? = null,
    var documentNumber: String? = null,
    var isCustomer: Boolean = false,
    var roles: List<UserRoleItemRequest>? = null

) {

    object Fields {
        const val password = "password"
        const val name = "name"
        const val email = "email"
        const val mobilePhone = "mobilePhone"
        const val documentType = "documentType"
        const val documentNumber = "documentNumber"
        const val isCustomer = "isCustomer"
        const val roles = "roles"

    }

}