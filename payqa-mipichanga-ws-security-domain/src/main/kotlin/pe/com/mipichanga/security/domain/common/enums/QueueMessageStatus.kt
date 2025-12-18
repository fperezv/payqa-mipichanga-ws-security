package pe.com.mipichanga.security.domain.common.enums

enum class QueueMessageStatus(val value: Int, val description: String) {

    SEND(1, "Enviado"),
    RECEIVED(2, "Recibido")

}