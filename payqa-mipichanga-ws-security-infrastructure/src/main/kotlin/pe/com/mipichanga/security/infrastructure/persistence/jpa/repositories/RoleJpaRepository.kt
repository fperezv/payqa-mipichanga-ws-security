package pe.com.mipichanga.security.infrastructure.persistence.jpa.repositories

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import pe.com.mipichanga.security.infrastructure.persistence.jpa.entities.RoleEntity

interface RoleJpaRepository : JpaRepository<RoleEntity, Int> {

    @Query("Select rl From role rl Inner Join rl.users rlusr Inner Join rlusr.user usr Where usr.id = :userId")
    fun findAllByUserId(@Param("userId") userId: Int): MutableList<RoleEntity>

}