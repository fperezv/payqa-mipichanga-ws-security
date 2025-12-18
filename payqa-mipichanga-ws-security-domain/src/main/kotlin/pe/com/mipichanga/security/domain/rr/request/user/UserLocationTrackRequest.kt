package pe.com.mipichanga.security.domain.rr.request.user

import java.math.BigDecimal

data class UserLocationTrackRequest(

    var userId: Int? = null,
    var latitude: BigDecimal? = null,
    var longitude: BigDecimal? = null,
    var altitude: BigDecimal? = null,
    var contentAsJSON: String? = null

) {

    object Fields {
        const val userId = "userId"
        const val latitude = "latitude"
        const val longitude = "longitude"
        const val altitude = "altitude"
        const val contentAsJSON = "contentAsJSON"
    }

}
