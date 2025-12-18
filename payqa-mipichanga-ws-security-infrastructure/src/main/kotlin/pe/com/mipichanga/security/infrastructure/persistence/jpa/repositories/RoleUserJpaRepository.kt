package pe.com.mipichanga.security.infrastructure.persistence.jpa.repositories

import org.springframework.data.jpa.repository.JpaRepository
import pe.com.mipichanga.security.infrastructure.persistence.jpa.entities.RoleUserEntity
import pe.com.mipichanga.security.infrastructure.persistence.jpa.entities.constraints.RoleUserId

interface RoleUserJpaRepository : JpaRepository<RoleUserEntity, RoleUserId>, RoleUserRepository