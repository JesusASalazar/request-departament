package ies.sotero.hernandez.request_departament.infrastructure.persistence.mapper

import ies.sotero.hernandez.request_departament.infrastructure.persistence.model.CategoriaEntity
import ies.sotero.hernandez.request_departament.web.dto.CategoriaReq
import ies.sotero.hernandez.request_departament.web.dto.CategoriaRes
import org.springframework.stereotype.Component

@Component
class CategoriaMapper : BusinessMapper<CategoriaEntity, CategoriaReq, CategoriaRes>() {

    override fun toResponse(entity: CategoriaEntity): CategoriaRes =
        CategoriaRes(
            nombre      = entity.businessKey,
            descripcion = entity.descripcion
        )

    override fun toEntity(request: CategoriaReq): CategoriaEntity =
        CategoriaEntity(
            businessKey = request.nombre,
            descripcion = request.descripcion
        )
}
