package pe.com.mipichanga.security.infrastructure.persistence.jpa.entities

import pe.com.mipichanga.security.infrastructure.persistence.jpa.entities.constraints.RoleUserId
import java.io.Serializable
import javax.persistence.*

@NamedNativeQueries(
    NamedNativeQuery(
        name = "RoleUser.Delete",
        query = "Delete From RoleUser Where IdRl = ? And IdUsr = ?"
    )
)

@Entity(name = "roleUser")
@Table(name = "RoleUser")
open class RoleUserEntity(

    @EmbeddedId
    open var id: RoleUserId? = null,

    @ManyToOne
    @MapsId("roleId")
    @JoinColumn(name = "IdRl")
    open var role: RoleEntity? = null,

    @ManyToOne
    @MapsId("userId")
    @JoinColumn(name = "IdUsr")
    open var user: UserEntity? = null

) : Serializable