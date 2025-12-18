package pe.com.mipichanga.security.service.internal

import dev.payqa.scaffolding.apicrud.data.enums.DataErrorEnum
import dev.payqa.scaffolding.apicrud.data.exceptions.DataException
import dev.payqa.scaffolding.utils.common.CodeUtils
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service
import pe.com.mipichanga.security.infrastructure.persistence.jpa.entities.AuthorizerCodeEntity
import pe.com.mipichanga.security.infrastructure.persistence.jpa.entities.UserEntity
import pe.com.mipichanga.security.infrastructure.persistence.jpa.repositories.AuthorizerCodeJpaRepository
import pe.com.mipichanga.security.service.AuthorizerCodeService

@Service
open class DefaultAuthorizerCodeService(
    private val authorizerCodeRepository: AuthorizerCodeJpaRepository
) : AuthorizerCodeService {

    companion object {
        private val log = LoggerFactory.getLogger(AuthorizerCodeService::class.java.simpleName)
    }

    override fun register(userId: Int): String {
        authorizerCodeRepository.findAllByUserIdAndActive(userId)
            .forEach {
                if (authorizerCodeRepository.disable(it.id) != 1)
                    log.debug("Ha ocurrido un error en la inhabilitación del código autorizador: $it")
            }

        val authorizerCode = CodeUtils.generateCode()
        if (authorizerCodeRepository.register(
                AuthorizerCodeEntity(
                    user = UserEntity(id = userId),
                    code = authorizerCode
                )
            ) == 1
        )
            return authorizerCode
        throw DataException(
            DataErrorEnum.INVALID_OPERATION,
            "Ha ocurrido un error en la generación del código, por favor revise el log"
        )
    }

    override fun isValid(code: String, userId: Int): Boolean = authorizerCodeRepository.isValid(code, userId)

}