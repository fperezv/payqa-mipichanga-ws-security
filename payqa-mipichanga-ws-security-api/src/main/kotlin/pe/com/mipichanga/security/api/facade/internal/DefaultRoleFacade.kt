package pe.com.mipichanga.security.api.facade.internal

import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service
import dev.payqa.scaffolding.apicrud.design.models.Data
import pe.com.mipichanga.security.api.facade.RoleFacade
import pe.com.mipichanga.security.domain.models.RoleModel
import pe.com.mipichanga.security.service.RoleService

@Service
open class DefaultRoleFacade(
    private val roleService: RoleService
) : RoleFacade {

    companion object {
        private val log = LoggerFactory.getLogger(RoleFacade::class.java.simpleName)
    }

    override fun listAll(): Data<RoleModel> {
        log.info("Method listAll in RoleFacade.")
        val data = roleService.listAll()
        log.info("Method listAll in RoleFacade. [data=$data]")
        return data
    }

}