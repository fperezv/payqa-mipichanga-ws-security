package pe.com.mipichanga.security.infrastructure.persistence.jpa.repositories

import org.springframework.data.jpa.repository.JpaRepository
import pe.com.mipichanga.security.infrastructure.persistence.jpa.entities.AuthorizerCodeEntity

interface AuthorizerCodeJpaRepository : JpaRepository<AuthorizerCodeEntity, Int>, AuthorizerCodeRepository {

    fun findAllByUserIdAndActive(userId: Int, active: Boolean = true): List<AuthorizerCodeEntity>

}