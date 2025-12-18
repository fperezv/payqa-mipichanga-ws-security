package pe.com.mipichanga.security.domain.common.properties

import java.util.*

object MessagesProperties {

    private val bundle = ResourceBundle.getBundle("messages")

    val userLoginInvalidCredentials: String = bundle.getString("user.login.invalidCredentials")
    val userChangePasswordUnexpectedError: String = bundle.getString("user.changePassword.unexpectedError")
    val userUpdateFirebaseTokenUnexpectedError: String = bundle.getString("user.updateFirebaseToken.unexpectedError")
    val userValidateUnexpectedError: String = bundle.getString("user.validate.unexpectedError")
    val userEnableUnexpectedError: String = bundle.getString("user.enable.unexpectedError")
    val userDisableUnexpectedError: String = bundle.getString("user.disable.unexpectedError")

    fun userFindByIdNotFound(id: Int): String = String.format(bundle.getString("user.findById.notFound"), id)

    fun userFindByCodeNotFound(code: String): String = String.format(bundle.getString("user.findByCode.notFound"), code)

    fun userFindByEmailNotFound(email: String): String =
        String.format(bundle.getString("user.findByEmail.notFound"), email)

    fun userFindBySocialIdNotFound(socialId: String): String =
        String.format(bundle.getString("user.findBySocialId.notFound"), socialId)

    fun userSaveExistsEmail(email: String): String = String.format(bundle.getString("user.save.existsEmail"), email)

}