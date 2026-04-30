package ies.sotero.hernandez.request_departament.infrastructure.persistence.mapper

import ies.sotero.hernandez.request_departament.infrastructure.persistence.model.PedidoEntity
import ies.sotero.hernandez.request_departament.infrastructure.service.CustomerService
import ies.sotero.hernandez.request_departament.infrastructure.service.RestauranteService
import ies.sotero.hernandez.request_departament.web.dto.LineItemRes
import ies.sotero.hernandez.request_departament.web.dto.PedidoReq
import ies.sotero.hernandez.request_departament.web.dto.PedidoRes
import org.springframework.stereotype.Component

@Component
class PedidoMapper(
    private val customerService: CustomerService,
    private val restauranteService: RestauranteService
) : BusinessMapper<PedidoEntity, PedidoReq, PedidoRes>() {

    override fun toResponse(entity: PedidoEntity): PedidoRes =
        PedidoRes(
            codigo           = entity.businessKey,
            fecha            = entity.fecha,
            customerEmail    = entity.customer.businessKey,
            restauranteCorreo = entity.restaurante.businessKey,
            enviado          = entity.enviado,
            productos        = entity.pedidosProductos.map {
                LineItemRes(nombreProducto = it.producto.businessKey, unidades = it.unidades)
            }
        )

    override fun toEntity(request: PedidoReq): PedidoEntity =
        PedidoEntity(
            fecha       = request.fecha,
            customer    = customerService.get(request.customerEmail),
            restaurante = restauranteService.get(request.restauranteCorreo)
        )
}
