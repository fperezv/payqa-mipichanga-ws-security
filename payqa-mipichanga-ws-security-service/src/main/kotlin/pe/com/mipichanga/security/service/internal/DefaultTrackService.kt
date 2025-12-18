package pe.com.mipichanga.security.service.internal

import org.springframework.stereotype.Service
import pe.com.mipichanga.security.domain.models.LocationTrackModel
import pe.com.mipichanga.security.infrastructure.persistence.mongo.mapper.LocationTrackModelMapper
import pe.com.mipichanga.security.infrastructure.persistence.mongo.repositories.LocationTrackRepository
import pe.com.mipichanga.security.service.TrackService

@Service
open class DefaultTrackService(
    private val locationTrackRepository: LocationTrackRepository
) : TrackService {

    override fun registerLocation(track: LocationTrackModel): LocationTrackModel =
        LocationTrackModelMapper.inverseMap(
            locationTrackRepository.save(
                LocationTrackModelMapper.map(track)
            )
        )

}