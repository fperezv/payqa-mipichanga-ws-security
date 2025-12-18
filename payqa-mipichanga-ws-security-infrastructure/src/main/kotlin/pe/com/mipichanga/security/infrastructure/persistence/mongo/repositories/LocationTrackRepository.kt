package pe.com.mipichanga.security.infrastructure.persistence.mongo.repositories

import org.springframework.data.mongodb.repository.MongoRepository
import pe.com.mipichanga.security.infrastructure.persistence.mongo.entities.LocationTrackEntity

interface LocationTrackRepository : MongoRepository<LocationTrackEntity, String>