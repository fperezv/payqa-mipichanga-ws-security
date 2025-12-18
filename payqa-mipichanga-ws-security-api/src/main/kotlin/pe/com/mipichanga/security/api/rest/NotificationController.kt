package pe.com.mipichanga.security.api.rest

import dev.payqa.scaffolding.apicrud.design.rest.rr.response.spring.ResponseEntityAccepted
import org.slf4j.LoggerFactory
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import pe.com.mipichanga.security.api.facade.NotificationFacade
import pe.com.mipichanga.security.domain.rr.request.notification.SendNotificationRequest

@RestController
@RequestMapping("/api-notification")
open class NotificationController(
    private val notificationFacade: NotificationFacade
) {

    companion object {
        private val log = LoggerFactory.getLogger(NotificationController::class.java)
    }

    @PostMapping("/send")
    fun sendToUser(@RequestBody request: SendNotificationRequest): ResponseEntityAccepted {
        log.info("[sendToUser] init. [request=$request]")
        notificationFacade.sendToUser(request)
        log.info("[sendToUser] end.")
        return ResponseEntityAccepted.build()
    }

}