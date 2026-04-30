package ies.sotero.hernandez.request_departament.infrastructure.service

import ies.sotero.hernandez.request_departament.infrastructure.persistence.model.PedidoEntity
import ies.sotero.hernandez.request_departament.infrastructure.persistence.model.PedidoProductoEntity
import ies.sotero.hernandez.request_departament.infrastructure.persistence.repository.PedidoRepository
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class PedidoService(
    repository: PedidoRepository,
    private val customerService: CustomerService,
    private val restauranteService: RestauranteService,
    private val pedidoProductoService: PedidoProductoService
) : BusinessService<PedidoEntity, String, PedidoRepository>(repository) {

    @Transactional
    override fun create(request: PedidoEntity): PedidoEntity {
        throwIfExists(request.businessKey)
        return save(request)
    }

    @Transactional
    override fun update(businessKey: String, request: PedidoEntity): PedidoEntity =
        get(businessKey)
            .also { it.enviado = request.enviado }
            .let  { save(it) }

    @Transactional
    override fun delete(businessKey: String) {
        val pedido = get(businessKey)
        pedidoProductoService.removeAllByPedido(pedido)
        repository.deleteByBusinessKey(businessKey)
    }

    // -- Consultas por relaciones --

    fun findByCustomer(customerEmail: String, pageable: Pageable): Page<PedidoEntity> =
        repository.findByCustomer(customerService.get(customerEmail), pageable)

    fun countByCustomer(customerEmail: String): Long =
        repository.countByCustomer(customerService.get(customerEmail))

    fun findByRestaurante(correo: String, pageable: Pageable): Page<PedidoEntity> =
        repository.findByRestaurante(restauranteService.get(correo), pageable)

    fun countByRestaurante(correo: String): Long =
        repository.countByRestaurante(restauranteService.get(correo))

    // -- Líneas de pedido: API pública delegada en PedidoProductoService --

    fun getProductos(codigoPedido: String): List<PedidoProductoEntity> =
        pedidoProductoService.findByPedido(get(codigoPedido))

    fun countProductos(codigoPedido: String): Int =
        pedidoProductoService.countByPedido(get(codigoPedido))

    fun sumUnidades(codigoPedido: String): Int =
        pedidoProductoService.sumUnidadesByPedido(get(codigoPedido))

    @Transactional
    fun addProducto(codigoPedido: String, nombreProducto: String, unidades: Int): PedidoProductoEntity {
        require(unidades > 0) { "unidades must be positive" }
        return pedidoProductoService.add(get(codigoPedido), nombreProducto, unidades)
    }

    @Transactional
    fun removeProducto(codigoPedido: String, nombreProducto: String) =
        pedidoProductoService.remove(get(codigoPedido), nombreProducto)

    @Transactional
    fun updateUnidades(codigoPedido: String, nombreProducto: String, unidades: Int): PedidoProductoEntity {
        require(unidades > 0) { "unidades must be positive" }
        return pedidoProductoService.updateUnidades(get(codigoPedido), nombreProducto, unidades)
    }
}
