package pe.com.mipichanga.security.service

import dev.payqa.scaffolding.apicrud.design.models.Data
import pe.com.mipichanga.security.domain.models.RoleModel

interface RoleService {

    fun listAll(): Data<RoleModel>

    fun listByUser(id: Int): Data<RoleModel>

    fun assignToUser(id: Int, userId: Int)

    fun unAssignToUser(id: Int, userId: Int)

}