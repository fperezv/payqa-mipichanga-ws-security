package pe.com.mipichanga.security.infrastructure.persistence.jpa.repositories

interface RoleUserRepository {

    fun deleteById(userId: Int, roleId: Int): Int

}