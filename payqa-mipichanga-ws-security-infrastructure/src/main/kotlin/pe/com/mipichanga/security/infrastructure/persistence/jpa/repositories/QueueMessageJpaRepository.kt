package pe.com.mipichanga.security.infrastructure.persistence.jpa.repositories

import org.springframework.data.jpa.repository.JpaRepository
import pe.com.mipichanga.security.infrastructure.persistence.jpa.entities.QueueMessageEntity

interface QueueMessageJpaRepository : JpaRepository<QueueMessageEntity, Int>