package pe.com.mipichanga.security.service.internal

import org.springframework.stereotype.Service
import dev.payqa.scaffolding.apicrud.data.enums.DataErrorEnum
import dev.payqa.scaffolding.apicrud.data.exceptions.DataException
import dev.payqa.scaffolding.apicrud.design.models.Data
import org.springframework.transaction.annotation.Transactional
import pe.com.mipichanga.security.domain.models.RoleModel
import pe.com.mipichanga.security.infrastructure.persistence.jpa.entities.RoleEntity
import pe.com.mipichanga.security.infrastructure.persistence.jpa.entities.RoleUserEntity
import pe.com.mipichanga.security.infrastructure.persistence.jpa.entities.UserEntity
import pe.com.mipichanga.security.infrastructure.persistence.jpa.entities.constraints.RoleUserId
import pe.com.mipichanga.security.infrastructure.persistence.jpa.mapper.RoleModelMapper
import pe.com.mipichanga.security.infrastructure.persistence.jpa.repositories.RoleJpaRepository
import pe.com.mipichanga.security.infrastructure.persistence.jpa.repositories.RoleUserJpaRepository
import pe.com.mipichanga.security.service.RoleService

@Service
open class DefaultRoleService(
    private val roleRepository: RoleJpaRepository,
    private val roleUserJpaRepository: RoleUserJpaRepository
) : RoleService {

    override fun listAll(): Data<RoleModel> =
        Data.of(
            RoleModelMapper.inverseMap(
                roleRepository.findAll()
            )
        )

    override fun listByUser(id: Int): Data<RoleModel> =
        Data.of(
            RoleModelMapper.inverseMap(
                roleRepository.findAllByUserId(id)
            )
        )

    override fun assignToUser(id: Int, userId: Int) {
        roleUserJpaRepository.save(
            RoleUserEntity(
                id = RoleUserId(
                    roleId = id,
                    userId = userId
                ),
                role = RoleEntity(id = id),
                user = UserEntity(id = userId)
            )
        )
    }

    @Transactional
    override fun unAssignToUser(id: Int, userId: Int) {
        if (roleUserJpaRepository.deleteById(roleId = id, userId = userId) != 1)
            throw DataException(DataErrorEnum.INVALID_OPERATION, "")
    }


}