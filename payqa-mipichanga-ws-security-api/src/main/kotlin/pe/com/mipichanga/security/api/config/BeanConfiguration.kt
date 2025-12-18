package pe.com.mipichanga.security.api.config

import dev.payqa.scaffolding.apicrud.communication.firebase.connector.FirebaseConnector
import dev.payqa.scaffolding.utils.security.EncryptUtils
import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
open class BeanConfiguration(
    @Value("\${encrypt.seed}") val encryptSeed: String,
    @Value("\${firebase.config.path}") val firebaseConfigPath: String
) {

    @Bean
    fun encryptUtils(): EncryptUtils = EncryptUtils(encryptSeed.toInt())

    @Bean
    fun firebaseConnector(): FirebaseConnector = FirebaseConnector(firebaseConfigPath);

}