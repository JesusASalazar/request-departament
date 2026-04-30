package ies.sotero.hernandez.request_departament.infrastructure.persistence.mapper

import ies.sotero.hernandez.request_departament.infrastructure.persistence.model.ProductoEntity
import ies.sotero.hernandez.request_departament.infrastructure.service.CategoriaService
import ies.sotero.hernandez.request_departament.web.dto.ProductoReq
import ies.sotero.hernandez.request_departament.web.dto.ProductoRes
import org.springframework.stereotype.Component

@Component
class ProductoMapper(
    private val categoriaService: CategoriaService
) : BusinessMapper<ProductoEntity, ProductoReq, ProductoRes>() {

    override fun toResponse(entity: ProductoEntity): ProductoRes =
        ProductoRes(
            nombre      = entity.businessKey,
            descripcion = entity.descripcion,
            peso        = entity.peso,
            stock       = entity.stock,
            categoria   = entity.categoria.businessKey
        )

    override fun toEntity(request: ProductoReq): ProductoEntity =
        ProductoEntity(
            businessKey = request.nombre,
            descripcion = request.descripcion,
            peso        = request.peso,
            stock       = request.stock,
            categoria   = categoriaService.get(request.categoria)
        )
}
