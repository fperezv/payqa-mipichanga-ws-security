package pe.com.mipichanga.security.service.mail.enums

enum class MailEnum(val address: String, val asName: String) {

    VALIDATION("validacion@mipichanga.com.pe", "Validación [Mi Pichanga]"),
    NO_REPLY("no-reply@mipichanga.com.pe", "[Mi Pichanga]"),
    CONTACT("contacto@mipichanga.com.pe", "[Mi Pichanga]");

    val mailTo = "mailto:$address"

}