package pe.com.mipichanga.security.service

import pe.com.mipichanga.security.domain.models.LocationTrackModel

interface TrackService {

    fun registerLocation(track: LocationTrackModel): LocationTrackModel

}