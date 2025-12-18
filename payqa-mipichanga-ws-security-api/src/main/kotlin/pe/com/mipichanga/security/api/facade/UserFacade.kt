package pe.com.mipichanga.security.api.facade

import dev.payqa.scaffolding.apicrud.design.models.Page
import dev.payqa.scaffolding.apicrud.design.rest.rr.request.PaginateRequest
import pe.com.mipichanga.security.domain.models.UserModel
import pe.com.mipichanga.security.domain.rr.request.user.*
import pe.com.mipichanga.security.domain.rr.response.user.UserLoginSocialResponse

interface UserFacade {

    fun loginCMS(request: UserLoginCMSRequest): UserModel

    fun loginAPP(request: UserLoginAPPRequest): UserModel

    fun loginSocial(request: UserLoginSocialRequest): UserLoginSocialResponse

    fun requestCode(id: Int)

    fun requestPassword(email: String): UserModel

    fun paginate(request: PaginateRequest<UserModel>): Page<UserModel>

    fun findById(id: Int): UserModel

    fun findByEmail(email: String): UserModel

    fun register(request: UserRegisterRequest): UserModel

    fun registerLocation(request: UserLocationTrackRequest)

    fun update(request: UserUpdateRequest): UserModel

    fun updatePassword(id: Int, request: UserUpdatePasswordRequest)

    fun updateFirebaseToken(id: Int, firebaseToken: String)

    fun check(code: String, userId: Int)

    fun validate(code: String, userId: Int)

    fun welcome(userId: Int)

    fun disable(id: Int)

    fun delete(id: Int)

}