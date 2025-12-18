package pe.com.mipichanga.security.domain.models

import dev.payqa.scaffolding.apicrud.design.models.Model

data class RoleModel(

    val id: Int = 0,
    val name: String = "",
    val isForApp: Boolean = false,
    val description: String? = null

) : Model()