package pe.com.mipichanga.security.api

import org.springframework.boot.SpringApplication
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.autoconfigure.domain.EntityScan
import org.springframework.context.annotation.ComponentScan
import org.springframework.data.jpa.repository.config.EnableJpaAuditing
import org.springframework.data.jpa.repository.config.EnableJpaRepositories
import org.springframework.data.mongodb.config.EnableMongoAuditing
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories

@EntityScan(
    basePackages = [
        "pe.com.mipichanga.security.infrastructure.persistence.jpa.entities",
        "pe.com.mipichanga.security.infrastructure.persistence.mongo.entities"
    ]
)
@EnableJpaRepositories(basePackages = ["pe.com.mipichanga.security.infrastructure.persistence.jpa.repositories"])
@EnableMongoRepositories(basePackages = ["pe.com.mipichanga.security.infrastructure.persistence.mongo.repositories"])
@ComponentScan(
    basePackages = [
        "pe.com.mipichanga.security",
        "dev.payqa.scaffolding.apicrud.design.rest",
        "dev.payqa.scaffolding.apicrud.communication.firebase"
    ]
)
@EnableJpaAuditing
@EnableMongoAuditing
@SpringBootApplication(scanBasePackages = ["pe.com.mipichanga.security"])
class SecurityApplication

fun main(args: Array<String>) {
    SpringApplication.run(SecurityApplication::class.java, *args)
}