package pe.com.mipichanga.security.infrastructure.persistence.jpa.mapper

import dev.payqa.scaffolding.apicrud.design.models.mapper.ModelMapper
import pe.com.mipichanga.security.domain.models.RoleModel
import pe.com.mipichanga.security.infrastructure.persistence.jpa.entities.RoleEntity

object RoleModelMapper : ModelMapper<RoleModel, RoleEntity>() {

    override fun map(input: RoleModel): RoleEntity =
        with(input) {
            RoleEntity(
                id = id,
                name = name,
                isForApp = isForApp,
                description = description
            )
        }


    override fun inverseMap(input: RoleEntity): RoleModel =
        with(input) {
            RoleModel(
                id = id,
                name = name,
                isForApp = isForApp,
                description = description
            )
        }

}