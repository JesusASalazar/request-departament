package ies.sotero.hernandez.request_departament.infrastructure.service

import ies.sotero.hernandez.request_departament.infrastructure.persistence.model.PedidoEntity
import ies.sotero.hernandez.request_departament.infrastructure.persistence.model.PedidoProductoEntity
import ies.sotero.hernandez.request_departament.infrastructure.persistence.repository.PedidoProductoRepository
import jakarta.persistence.EntityNotFoundException
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

// Bridge interno: coordina líneas de pedido y stock. Sin controller. Sin resolución de BK propia para pedido.
@Service
@Transactional(readOnly = true)
class PedidoProductoService(
    private val repository: PedidoProductoRepository,
    private val productoService: ProductoService
) {

    fun findByPedido(pedido: PedidoEntity): List<PedidoProductoEntity> =
        repository.findByPedido(pedido)

    fun countByPedido(pedido: PedidoEntity): Int =
        repository.countByPedido(pedido)

    fun sumUnidadesByPedido(pedido: PedidoEntity): Int =
        repository.sumUnidadesByPedido(pedido)

    @Transactional
    fun add(pedido: PedidoEntity, nombreProducto: String, unidades: Int): PedidoProductoEntity {
        require(unidades > 0) { "unidades must be positive" }
        val producto = productoService.get(nombreProducto)
        if (repository.existsByPedidoAndProducto(pedido, producto))
            throw IllegalStateException("Producto $nombreProducto already in pedido ${pedido.businessKey}")
        productoService.adjustStock(nombreProducto, -unidades)
        return repository.save(PedidoProductoEntity(pedido = pedido, producto = producto, unidades = unidades))
    }

    @Transactional
    fun updateUnidades(pedido: PedidoEntity, nombreProducto: String, unidades: Int): PedidoProductoEntity {
        require(unidades > 0) { "unidades must be positive" }
        val producto = productoService.get(nombreProducto)
        val lineItem = repository.findByPedidoAndProducto(pedido, producto)
            .orElseThrow { EntityNotFoundException("$nombreProducto not in pedido ${pedido.businessKey}") }
        productoService.adjustStock(nombreProducto, lineItem.unidades - unidades)
        lineItem.unidades = unidades
        return repository.save(lineItem)
    }

    @Transactional
    fun remove(pedido: PedidoEntity, nombreProducto: String) {
        val producto = productoService.get(nombreProducto)
        val lineItem = repository.findByPedidoAndProducto(pedido, producto)
            .orElseThrow { EntityNotFoundException("$nombreProducto not in pedido ${pedido.businessKey}") }
        productoService.adjustStock(nombreProducto, lineItem.unidades)
        repository.delete(lineItem)
    }

    @Transactional
    fun removeAllByPedido(pedido: PedidoEntity) {
        repository.findByPedido(pedido).forEach { lineItem ->
            productoService.adjustStock(lineItem.producto.businessKey, lineItem.unidades)
        }
        repository.deleteByPedido(pedido)
    }
}
