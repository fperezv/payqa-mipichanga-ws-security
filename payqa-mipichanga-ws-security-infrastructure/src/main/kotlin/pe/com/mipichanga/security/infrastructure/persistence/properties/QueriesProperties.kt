package pe.com.mipichanga.security.infrastructure.persistence.properties

import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.PropertySource

@Configuration
@PropertySource("classpath:queries.properties")
open class QueriesProperties(

    @Value("\${user.isCustomer}")
    val userIsCustomer: String,

    @Value("\${user.updatePassword}")
    val userUpdatePassword: String,

    @Value("\${user.validate}")
    val userValidate: String,

    @Value("\${user.disable}")
    val userDisable: String,

    @Value("\${user.enable}")
    val userEnable: String,

    @Value("\${authorizerCode.register}")
    val authorizerCodeRegister: String,

    @Value("\${authorizerCode.isValid}")
    val authorizerCodeIsValid: String,

    @Value("\${authorizerCode.disable}")
    val authorizerCodeDisable: String

)