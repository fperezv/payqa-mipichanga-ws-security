package pe.com.mipichanga.security.infrastructure.persistence.jpa.entities.constraints

import java.io.Serializable
import javax.persistence.Column
import javax.persistence.Embeddable

@Embeddable
open class RoleUserId(

    @Column(name = "IdRl")
    open var roleId: Int? = null,

    @Column(name = "IdUsr")
    open var userId: Int? = null

) : Serializable