package pe.com.mipichanga.security.infrastructure.persistence.mongo.entities

import org.springframework.data.annotation.CreatedDate
import org.springframework.data.mongodb.core.mapping.Document
import java.math.BigDecimal
import java.util.*

@Document(collection = "locationTrack")
open class LocationTrackEntity(

    open var id: String? = null,
    open var userId: Int? = null,
    open var latitude: BigDecimal? = null,
    open var longitude: BigDecimal? = null,
    open var altitude: BigDecimal? = null,
    open var json: String? = null,
    @CreatedDate open var createDate: Date? = null

)