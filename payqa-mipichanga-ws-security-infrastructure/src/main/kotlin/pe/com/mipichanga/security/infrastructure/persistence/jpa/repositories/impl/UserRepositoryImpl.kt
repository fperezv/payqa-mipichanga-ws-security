package pe.com.mipichanga.security.infrastructure.persistence.jpa.repositories.impl

import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Repository
import dev.payqa.scaffolding.apicrud.data.persistence.HelpRepository
import dev.payqa.scaffolding.apicrud.data.persistence.PageEntity
import pe.com.mipichanga.security.infrastructure.persistence.enums.StoredProcedureParam
import pe.com.mipichanga.security.infrastructure.persistence.jpa.entities.UserEntity
import pe.com.mipichanga.security.infrastructure.persistence.jpa.repositories.UserRepository
import pe.com.mipichanga.security.infrastructure.persistence.properties.QueriesProperties
import java.math.BigInteger
import javax.persistence.EntityManager

typealias UserList = List<UserEntity>

@Suppress("UNCHECKED_CAST")
@Repository
open class UserRepositoryImpl(
    private val manager: EntityManager,
    private val queries: QueriesProperties
) : HelpRepository(), UserRepository {

    override fun paginate(
        pageable: Pageable,
        order: String?,
        column: String?,
        filter: String?
    ): PageEntity<UserEntity> {
        val storedProcedureQuery = manager.createNamedStoredProcedureQuery("User.Paginate")
            .setParameter(StoredProcedureParam.PAGE.key, pageable.pageNumber)
            .setParameter(StoredProcedureParam.SIZE.key, pageable.pageSize)
            .setParameter(StoredProcedureParam.SORT_ORDER.key, order)
            .setParameter(StoredProcedureParam.SORT_COLUMN.key, column)
            .setParameter(StoredProcedureParam.FILTER.key, super.convertForLike(filter))
        return PageEntity(
            items = storedProcedureQuery.resultList as UserList,
            total = storedProcedureQuery.getOutputParameterValue(StoredProcedureParam.TOTAL.key) as Long,
            page = pageable.pageNumber
        )
    }

    override fun isCustomer(id: Int): Boolean =
        (manager.createNativeQuery(queries.userIsCustomer)
            .setParameter(1, id)
            .singleResult as BigInteger) > BigInteger.ZERO

    override fun registerAsCustomer(user: UserEntity) {
        manager.createNamedQuery("User.RegisterAsCustomer")
            .setParameter(1, user.id)
            .setParameter(2, user.name)
            .executeUpdate()
    }

    override fun updatePassword(id: Int, password: String): Int =
        manager.createNativeQuery(queries.userUpdatePassword)
            .setParameter(1, password)
            .setParameter(2, id)
            .executeUpdate()

    override fun updateFirebaseToken(id: Int, firebaseToken: String): Int =
        manager.createNamedQuery("User.UpdateFirebaseToken")
            .setParameter(1, firebaseToken)
            .setParameter(2, id)
            .executeUpdate()

    override fun validate(id: Int): Int =
        manager.createNativeQuery(queries.userValidate)
            .setParameter(1, id)
            .executeUpdate()

    override fun disable(id: Int): Int =
        manager.createNativeQuery(queries.userDisable)
            .setParameter(1, id)
            .executeUpdate()

    override fun enable(id: Int): Int =
        manager.createNativeQuery(queries.userEnable)
            .setParameter(1, id)
            .executeUpdate()

    override fun delete(id: Int) {
        manager.createNamedStoredProcedureQuery("User.Delete")
            .setParameter(StoredProcedureParam.ID.key, id)
            .execute()
    }

}