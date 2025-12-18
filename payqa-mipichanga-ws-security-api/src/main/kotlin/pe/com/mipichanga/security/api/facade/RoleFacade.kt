package pe.com.mipichanga.security.api.facade

import dev.payqa.scaffolding.apicrud.design.models.Data
import pe.com.mipichanga.security.domain.models.RoleModel

interface RoleFacade {

    fun listAll(): Data<RoleModel>

}