package pe.com.mipichanga.security.infrastructure.persistence.jpa.repositories

import pe.com.mipichanga.security.infrastructure.persistence.jpa.entities.AuthorizerCodeEntity

interface AuthorizerCodeRepository {

    fun register(authorizerCode: AuthorizerCodeEntity): Int

    fun isValid(code: String, userId: Int): Boolean

    fun disable(id: Int): Int

}