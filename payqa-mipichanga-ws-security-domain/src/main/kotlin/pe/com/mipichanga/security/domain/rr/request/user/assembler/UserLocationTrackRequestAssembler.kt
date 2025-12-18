package pe.com.mipichanga.security.domain.rr.request.user.assembler

import dev.payqa.scaffolding.apicrud.data.exceptions.ValidationException
import pe.com.mipichanga.security.domain.models.LocationTrackModel
import pe.com.mipichanga.security.domain.rr.request.user.UserLocationTrackRequest

object UserLocationTrackRequestAssembler {

    fun toModel(request: UserLocationTrackRequest): LocationTrackModel {
        ValidationException.checkNotNull(request.userId, UserLocationTrackRequest.Fields.userId)
        ValidationException.checkNotNull(request.latitude, UserLocationTrackRequest.Fields.latitude)
        ValidationException.checkNotNull(request.longitude, UserLocationTrackRequest.Fields.longitude)
        return LocationTrackModel(
            userId = request.userId!!,
            latitude = request.latitude!!,
            longitude = request.longitude!!,
            altitude = request.altitude,
            json = request.contentAsJSON ?: ""
        )
    }

}