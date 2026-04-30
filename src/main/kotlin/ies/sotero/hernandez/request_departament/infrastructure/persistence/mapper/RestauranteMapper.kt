package ies.sotero.hernandez.request_departament.infrastructure.persistence.mapper

import ies.sotero.hernandez.request_departament.infrastructure.persistence.model.RestauranteEntity
import ies.sotero.hernandez.request_departament.web.dto.RestauranteReq
import ies.sotero.hernandez.request_departament.web.dto.RestauranteRes
import org.springframework.stereotype.Component

@Component
class RestauranteMapper : BusinessMapper<RestauranteEntity, RestauranteReq, RestauranteRes>() {

    override fun toResponse(entity: RestauranteEntity): RestauranteRes =
        RestauranteRes(
            correo    = entity.businessKey,
            pais      = entity.pais,
            cp        = entity.cp,
            ciudad    = entity.ciudad,
            direccion = entity.direccion
        )

    override fun toEntity(request: RestauranteReq): RestauranteEntity =
        RestauranteEntity(
            businessKey = request.correo,
            clave       = request.clave,
            pais        = request.pais,
            cp          = request.cp,
            ciudad      = request.ciudad,
            direccion   = request.direccion
        )
}
