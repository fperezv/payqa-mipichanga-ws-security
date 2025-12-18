package pe.com.mipichanga.security.domain.rr.request.notification.assembler

import dev.payqa.scaffolding.apicrud.data.exceptions.ValidationException
import dev.payqa.scaffolding.utils.common.FunctionUtils
import pe.com.mipichanga.security.domain.common.enums.NotificationType
import pe.com.mipichanga.security.domain.rr.request.notification.SendNotificationRequest

object SendNotificationRequestAssembler {

    fun check(request: SendNotificationRequest) {
        ValidationException.checkNotNull(request.userId, SendNotificationRequest.Fields.userId)
        ValidationException.checkNotNull(request.type, SendNotificationRequest.Fields.type)
        ValidationException.checkTrue(
            FunctionUtils.areIn(request.type, NotificationType.values().map { it.key }),
            "Invalid notification type."
        )
        ValidationException.checkNotEmpty(request.content, SendNotificationRequest.Fields.content)
    }

}