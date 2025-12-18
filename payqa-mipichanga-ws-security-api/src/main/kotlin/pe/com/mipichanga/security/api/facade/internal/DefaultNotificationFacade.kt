package pe.com.mipichanga.security.api.facade.internal

import dev.payqa.scaffolding.apicrud.communication.firebase.expositor.MessagingExpositor
import dev.payqa.scaffolding.apicrud.data.enums.DataErrorEnum
import dev.payqa.scaffolding.apicrud.data.exceptions.DataException
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service
import pe.com.mipichanga.security.api.facade.NotificationFacade
import pe.com.mipichanga.security.domain.common.enums.NotificationType
import pe.com.mipichanga.security.domain.rr.request.notification.SendNotificationRequest
import pe.com.mipichanga.security.domain.rr.request.notification.assembler.SendNotificationRequestAssembler
import pe.com.mipichanga.security.service.UserService

@Service
open class DefaultNotificationFacade(
    private val userService: UserService,
    private val messagingExpositor: MessagingExpositor
) : NotificationFacade {

    companion object {
        private val log = LoggerFactory.getLogger(NotificationFacade::class.java)
    }

    override fun sendToUser(request: SendNotificationRequest) {
        log.info("[sendToUser] init. [request=$request]")

        SendNotificationRequestAssembler.check(request)

        val user = userService.findById(request.userId!!)

        messagingExpositor.send(
            request.title ?: "Mi Pichanga",
            request.content!!,
            mapOf(
                "type" to request.type!!,
                "click_action" to "FLUTTER_NOTIFICATION_CLICK"
            ),
            registrationTokens = listOf(
                user.firebaseToken ?: throw DataException(
                    DataErrorEnum.INVALID_OPERATION,
                    "User does not have firebase token assigned."
                )
            )
        )
    }

}