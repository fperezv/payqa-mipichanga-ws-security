package pe.com.mipichanga.security.infrastructure.persistence.jpa.entities

import org.hibernate.bytecode.enhance.internal.javassist.PersistentAttributesHelper
import org.springframework.data.annotation.LastModifiedDate
import java.util.*
import javax.persistence.*

@NamedStoredProcedureQueries(
    NamedStoredProcedureQuery(
        name = "User.Paginate",
        procedureName = "Sp_Sel_PaginateUser",
        parameters = [
            StoredProcedureParameter(name = "_page", type = Int::class, mode = ParameterMode.IN),
            StoredProcedureParameter(name = "_size", type = Int::class, mode = ParameterMode.IN),
            StoredProcedureParameter(name = "_sortOrder", type = String::class, mode = ParameterMode.IN),
            StoredProcedureParameter(name = "_sortColumn", type = String::class, mode = ParameterMode.IN),
            StoredProcedureParameter(name = "_filter", type = String::class, mode = ParameterMode.IN),
            StoredProcedureParameter(name = "_total", type = Long::class, mode = ParameterMode.OUT)
        ],
        resultClasses = [UserEntity::class]
    ),
    NamedStoredProcedureQuery(
        name = "User.Delete",
        procedureName = "Sp_Del_User",
        parameters = [
            StoredProcedureParameter(name = "_id", type = Int::class, mode = ParameterMode.IN)
        ]
    )
)

@NamedNativeQueries(
    NamedNativeQuery(
        name = "User.RegisterAsCustomer",
        query = "Insert into Customer (IdUsr, NamCst) Values (?, ?)"
    ),
    NamedNativeQuery(
        name = "User.UpdateFirebaseToken",
        query = "Update User Set FrbTkn = ? Where IdUsr = ?"
    )
)

@Entity(name = "user")
@Table(name = "User")
open class UserEntity(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IdUsr")
    open var id: Int = 0,

    @Column(name = "PwdUsr", updatable = false)
    open var password: String? = null,

    @Column(name = "EmailUsr")
    open var email: String = "",

    @Column(name = "NamUsr")
    open var name: String = "",

    @Column(name = "MblPhnUsr")
    open var mobilePhone: String? = null,

    @Column(name = "TpDocUsr")
    open var documentType: Int? = null,

    @Column(name = "IdDocUsr")
    open var documentNumber: String? = null,

    @Column(name = "FrbTkn", updatable = false)
    open var firebaseToken: String? = null,

    @Column(name = "SclId", updatable = false)
    open var socialId: String? = null,

    @Column(name = "SclNam", updatable = false)
    open var socialName: String? = null,

    @Column(name = "IsVld", insertable = false, updatable = false)
    open var isValid: Boolean = false,

    @Column(name = "IndAct", insertable = false)
    open var active: Boolean = true,

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "DaTCre", insertable = false, updatable = false)
    open var createDate: Date? = null,

    @LastModifiedDate
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "DaTUpd", insertable = false)
    open var updateDate: Date? = null,

    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY, cascade = [CascadeType.REMOVE])
    open var roles: MutableList<RoleUserEntity>? = null,

    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY, cascade = [CascadeType.REMOVE])
    open var codes: MutableList<AuthorizerCodeEntity>? = null

)