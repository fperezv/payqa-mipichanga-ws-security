package pe.com.mipichanga.security.domain.models

import com.fasterxml.jackson.annotation.JsonIgnore
import dev.payqa.scaffolding.apicrud.design.models.Model

open class UserModel(

    var id: Int = 0,
    @JsonIgnore var password: String? = null,
    var email: String = "",
    var name: String = "",
    var mobilePhone: String? = null,
    var documentType: Int? = null,
    var documentNumber: String? = null,
    var firebaseToken: String? = null,
    @JsonIgnore var socialId: String? = null,
    var socialName: String? = null,
    var token: String? = null,
    var isValid: Boolean = false,
    var active: Boolean = true,
    var roles: MutableList<RoleModel> = mutableListOf()

) : Model()