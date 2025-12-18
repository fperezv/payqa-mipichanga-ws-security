package pe.com.mipichanga.security.infrastructure.persistence.jpa.repositories.impl

import org.springframework.stereotype.Repository
import pe.com.mipichanga.security.infrastructure.persistence.jpa.entities.AuthorizerCodeEntity
import pe.com.mipichanga.security.infrastructure.persistence.jpa.repositories.AuthorizerCodeRepository
import pe.com.mipichanga.security.infrastructure.persistence.properties.QueriesProperties
import java.math.BigInteger
import javax.persistence.EntityManager

@Repository
open class AuthorizerCodeRepositoryImpl(
    private val manager: EntityManager,
    private val queries: QueriesProperties
) : AuthorizerCodeRepository {

    override fun register(authorizerCode: AuthorizerCodeEntity) =
        manager.createNativeQuery(queries.authorizerCodeRegister)
            .setParameter(1, authorizerCode.code)
            .setParameter(2, authorizerCode.user!!.id)
            .executeUpdate()

    override fun isValid(code: String, userId: Int): Boolean =
        (manager.createNativeQuery(queries.authorizerCodeIsValid)
            .setParameter(1, code)
            .setParameter(2, userId)
            .singleResult as BigInteger) > BigInteger.ZERO

    override fun disable(id: Int): Int =
        manager.createNativeQuery(queries.authorizerCodeDisable)
            .setParameter(1, id)
            .executeUpdate()

}