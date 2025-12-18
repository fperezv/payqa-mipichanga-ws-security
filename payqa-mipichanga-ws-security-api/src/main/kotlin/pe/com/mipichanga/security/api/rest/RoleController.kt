package pe.com.mipichanga.security.api.rest

import org.slf4j.LoggerFactory
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import dev.payqa.scaffolding.apicrud.design.models.Data
import pe.com.mipichanga.security.api.facade.RoleFacade
import pe.com.mipichanga.security.domain.models.RoleModel

@RestController
@RequestMapping("/api-role")
open class RoleController(
    private val roleFacade: RoleFacade
) {

    companion object {
        private val log = LoggerFactory.getLogger(RoleController::class.java.simpleName)
    }

    @GetMapping("/all")
    fun listAll(): ResponseEntity<Data<RoleModel>> {
        log.info("Method listAll in RoleController.")
        val data = roleFacade.listAll()
        log.info("Method listAll in RoleController. [response=$data]")
        return ResponseEntity.ok(data)
    }

}