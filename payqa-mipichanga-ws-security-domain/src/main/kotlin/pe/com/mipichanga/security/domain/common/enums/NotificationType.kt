package pe.com.mipichanga.security.domain.common.enums

enum class NotificationType(val key: String) {

    NOTIFICATION("notification"),
    RESERVE("reserve");

    companion object {
        fun valueFromKey(key: String): NotificationType = values().first { it.key == key }
    }

}