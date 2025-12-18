package pe.com.mipichanga.security.service

interface AuthorizerCodeService {

    fun register(userId: Int): String

    fun isValid(code: String, userId: Int): Boolean

}