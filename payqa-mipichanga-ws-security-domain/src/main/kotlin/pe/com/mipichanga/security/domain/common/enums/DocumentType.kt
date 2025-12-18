package pe.com.mipichanga.security.domain.common.enums

enum class DocumentType(val value: Int, val description: String) {

    DNI(1, "DNI"),
    CE(2, "Carnét de extranjería"),
    PASSPORT(3, "Pasaporte");

    companion object {
        fun fromValue(value: Int): DocumentType = values().first { it.value == value }
    }

}