package pe.com.mipichanga.security.infrastructure.persistence.jpa.entities

import java.io.Serializable
import java.util.*
import javax.persistence.*

@Entity(name = "authorizerCode")
@Table(name = "AuthorizerCode")
open class AuthorizerCodeEntity(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IdCd")
    open var id: Int = 0,

    @Column(name = "Code")
    open var code: String = "",

    @ManyToOne
    @JoinColumn(name = "IdUsr")
    open var user: UserEntity? = null,

    @Column(name = "IndAct")
    open var active: Boolean = true,

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "DaTVld", updatable = false)
    open var validateDate: Date? = null,

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "DaTCre", insertable = false, updatable = false)
    open var createDate: Date? = null

) : Serializable