package pe.com.mipichanga.security.infrastructure.persistence.mongo.mapper

import dev.payqa.scaffolding.apicrud.design.models.mapper.ModelMapper
import pe.com.mipichanga.security.domain.models.LocationTrackModel
import pe.com.mipichanga.security.infrastructure.persistence.mongo.entities.LocationTrackEntity
import java.math.BigDecimal

object LocationTrackModelMapper : ModelMapper<LocationTrackModel, LocationTrackEntity>() {

    override fun map(input: LocationTrackModel): LocationTrackEntity =
        with(input) {
            LocationTrackEntity(
                userId = userId,
                latitude = latitude,
                longitude = longitude,
                altitude = altitude,
                json = json,
                createDate = createDate
            )
        }

    override fun inverseMap(input: LocationTrackEntity): LocationTrackModel =
        with(input) {
            LocationTrackModel(
                userId = userId ?: 0,
                latitude = latitude ?: BigDecimal.ZERO,
                longitude = longitude ?: BigDecimal.ZERO,
                altitude = altitude,
                json = json ?: "",
                createDate = createDate
            )
        }

}