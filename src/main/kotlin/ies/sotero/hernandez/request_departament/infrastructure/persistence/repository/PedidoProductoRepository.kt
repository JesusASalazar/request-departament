package ies.sotero.hernandez.request_departament.infrastructure.persistence.repository

import ies.sotero.hernandez.request_departament.infrastructure.persistence.model.PedidoEntity
import ies.sotero.hernandez.request_departament.infrastructure.persistence.model.PedidoProductoEntity
import ies.sotero.hernandez.request_departament.infrastructure.persistence.model.ProductoEntity
import jakarta.transaction.Transactional
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import java.util.Optional

interface PedidoProductoRepository : JpaRepository<PedidoProductoEntity, Long> {

    fun findByPedido(pedido: PedidoEntity): List<PedidoProductoEntity>
    fun findByPedidoAndProducto(pedido: PedidoEntity, producto: ProductoEntity): Optional<PedidoProductoEntity>
    fun existsByPedidoAndProducto(pedido: PedidoEntity, producto: ProductoEntity): Boolean
    fun countByPedido(pedido: PedidoEntity): Int

    @Transactional
    fun deleteByPedido(pedido: PedidoEntity)

    @Query("SELECT COALESCE(SUM(pp.unidades),0) FROM PedidoProductoEntity pp WHERE pp.pedido = :pedido")
    fun sumUnidadesByPedido(@Param("pedido") pedido: PedidoEntity): Int
}
