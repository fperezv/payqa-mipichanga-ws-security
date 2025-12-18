package pe.com.mipichanga.security.infrastructure.persistence.jpa.repositories

import org.springframework.data.jpa.repository.JpaRepository
import pe.com.mipichanga.security.infrastructure.persistence.jpa.entities.UserEntity
import java.util.*

interface UserJpaRepository : JpaRepository<UserEntity, Int>, UserRepository {

    fun findByEmailAndPassword(email: String, password: String): Optional<UserEntity>

    fun findByEmail(email: String): Optional<UserEntity>

    fun findBySocialId(socialId: String): Optional<UserEntity>

    fun existsByEmail(email: String): Boolean

    fun existsByEmailAndIdIsNot(email: String, id: Int): Boolean

}