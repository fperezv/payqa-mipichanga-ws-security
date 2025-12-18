package pe.com.mipichanga.security.domain.models

import dev.payqa.scaffolding.apicrud.design.models.Model
import java.math.BigDecimal
import java.util.*

data class LocationTrackModel(

    val userId: Int = 0,
    val latitude: BigDecimal = BigDecimal.ZERO,
    val longitude: BigDecimal = BigDecimal.ZERO,
    val altitude: BigDecimal? = null,
    val json: String = "",
    val createDate: Date? = null

) : Model()