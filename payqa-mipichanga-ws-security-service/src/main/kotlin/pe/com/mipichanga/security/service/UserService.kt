package pe.com.mipichanga.security.service

import dev.payqa.scaffolding.apicrud.design.models.Page
import dev.payqa.scaffolding.apicrud.design.rest.rr.request.PaginateRequest
import pe.com.mipichanga.security.domain.models.UserModel

interface UserService {

    fun loginAsUser(identifier: String, password: String): UserModel

    fun loginAsCustomer(email: String, password: String): UserModel

    fun paginate(request: PaginateRequest<UserModel>): Page<UserModel>

    fun findById(id: Int): UserModel

    fun findByEmail(email: String): UserModel

    fun findBySocialId(socialId: String): UserModel

    /**
     * @param user
     * @param isFromCustomerMicroService
     * @param isAlsoCustomer
     */
    fun register(
        user: UserModel,
        isFromCustomerMicroService: Boolean = false,
        isAlsoCustomer: Boolean = false
    ): UserModel

    fun update(user: UserModel): UserModel

    fun checkPassword(id: Int, password: String): Boolean

    fun changePassword(id: Int, password: String)

    fun setFirebaseToken(id: Int, firebaseToken: String)

    fun validate(id: Int)

    fun enable(id: Int)

    fun disable(id: Int)

    fun delete(id: Int)

}