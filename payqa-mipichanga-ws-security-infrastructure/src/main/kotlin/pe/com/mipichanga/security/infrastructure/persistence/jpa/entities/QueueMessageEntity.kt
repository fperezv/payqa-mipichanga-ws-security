package pe.com.mipichanga.security.infrastructure.persistence.jpa.entities

import java.io.Serializable
import java.util.*
import javax.persistence.*

@Entity(name = "queueMessage")
@Table(name = "QueueMessage")
open class QueueMessageEntity(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IdQueMsg")
    open var id: Int = 0,

    @Column(name = "QueNam")
    open var queueName: String = "",

    @Column(name = "MsgCnt")
    open var messageContent: String = "",

    @Column(name = "MsgStts")
    open var status: Int = 0,

    @Column(name = "DaTSnd")
    open var sendDate: Date? = null,

    @Column(name = "DaTRcv")
    open var receiveDate: Date? = null

) : Serializable