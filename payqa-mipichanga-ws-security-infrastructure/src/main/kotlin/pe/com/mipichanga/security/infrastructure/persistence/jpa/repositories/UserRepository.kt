package pe.com.mipichanga.security.infrastructure.persistence.jpa.repositories

import org.springframework.data.domain.Pageable
import dev.payqa.scaffolding.apicrud.data.persistence.PageEntity
import pe.com.mipichanga.security.infrastructure.persistence.jpa.entities.UserEntity

interface UserRepository {

    fun paginate(
        pageable: Pageable, order: String?, column: String?, filter: String?
    ): PageEntity<UserEntity>

    fun isCustomer(id: Int): Boolean

    fun registerAsCustomer(user: UserEntity)

    fun updatePassword(id: Int, password: String): Int

    fun updateFirebaseToken(id: Int, firebaseToken: String): Int

    fun validate(id: Int): Int

    fun disable(id: Int): Int

    fun enable(id: Int): Int

    fun delete(id: Int)

}