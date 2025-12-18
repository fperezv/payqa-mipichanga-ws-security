package pe.com.mipichanga.security.infrastructure.persistence.jpa.repositories.impl

import org.springframework.stereotype.Repository
import pe.com.mipichanga.security.infrastructure.persistence.jpa.repositories.RoleUserRepository
import javax.persistence.EntityManager

@Repository
open class RoleUserRepositoryImpl(
    private val manager: EntityManager
) : RoleUserRepository {

    override fun deleteById(userId: Int, roleId: Int): Int =
        manager.createNamedQuery("RoleUser.Delete")
            .setParameter(1, roleId)
            .setParameter(2, userId)
            .executeUpdate()

}