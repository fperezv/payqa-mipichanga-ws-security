package pe.com.mipichanga.security.infrastructure.persistence.jpa.entities

import javax.persistence.*

@Entity(name = "role")
@Table(name = "Role")
open class RoleEntity(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IdRl")
    open var id: Int = 0,

    @Column(name = "NamRl")
    open var name: String = "",

    @Column(name = "DscRl")
    open var description: String? = null,

    @Column(name = "IsApp")
    open var isForApp: Boolean = true,

    @OneToMany(mappedBy = "role", fetch = FetchType.LAZY)
    open var users: MutableList<RoleUserEntity>? = null

)