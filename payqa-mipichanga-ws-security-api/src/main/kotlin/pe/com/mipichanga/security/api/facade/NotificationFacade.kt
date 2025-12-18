package pe.com.mipichanga.security.api.facade

import pe.com.mipichanga.security.domain.rr.request.notification.SendNotificationRequest

interface NotificationFacade {

    fun sendToUser(request: SendNotificationRequest)

}