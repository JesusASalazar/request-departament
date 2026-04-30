package ies.sotero.hernandez.request_departament.infrastructure.persistence.model

import jakarta.persistence.*

@Entity
@Table(
    name = "pedidos_productos",
    indexes = [
        Index(name = "pedidoproducto_pedido_idx",          columnList = "pedido"),
        Index(name = "pedidoproducto_pedido_producto_idx", columnList = "pedido, producto", unique = true)
    ]
)
class PedidoProductoEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private val id: Long? = null,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pedido", nullable = false)
    val pedido: PedidoEntity,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "producto", nullable = false)
    val producto: ProductoEntity,

    @Column(nullable = false)
    var unidades: Int
)