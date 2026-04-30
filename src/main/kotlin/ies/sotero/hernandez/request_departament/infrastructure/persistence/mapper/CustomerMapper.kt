package ies.sotero.hernandez.request_departament.infrastructure.persistence.mapper

import ies.sotero.hernandez.request_departament.infrastructure.persistence.model.CustomerEntity
import ies.sotero.hernandez.request_departament.web.dto.CustomerReq
import ies.sotero.hernandez.request_departament.web.dto.CustomerRes
import org.springframework.stereotype.Component

@Component
class CustomerMapper : BusinessMapper<CustomerEntity, CustomerReq, CustomerRes>() {

    override fun toResponse(entity: CustomerEntity): CustomerRes =
        CustomerRes(
            name  = entity.name,
            email = entity.businessKey,
            phone = entity.phone
        )

    override fun toEntity(request: CustomerReq): CustomerEntity =
        CustomerEntity(
            name        = request.name,
            businessKey = request.email,
            phone       = request.phone,
            password    = request.password
        )
}
