package pe.com.mipichanga.security.domain.rr.response.user

import pe.com.mipichanga.security.domain.models.UserModel

data class UserLoginSocialResponse(
    var firstTime: Boolean = false
) : UserModel() {

    constructor(user:  UserModel, firstTime: Boolean = false) : this(firstTime) {
        this.let { current ->
            with(user) {
                current.id = id
                current.email = email
                current.name = name
                current.mobilePhone = mobilePhone
                current.documentType = documentType
                current.documentNumber = documentNumber
                current.firebaseToken = firebaseToken
                current.socialName = socialName
                current.token = token
                current.isValid = isValid
                current.roles = roles
            }
        }
    }

}