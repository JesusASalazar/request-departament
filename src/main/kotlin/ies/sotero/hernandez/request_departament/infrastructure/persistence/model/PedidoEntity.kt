package ies.sotero.hernandez.request_departament.infrastructure.persistence.model

import jakarta.persistence.*
import java.time.LocalDate
import java.util.UUID

@Entity
@Table(
    name = "pedidos",
    indexes = [
        Index(name = "pedido_codigo_idx", columnList = "codigo", unique = true)
    ]
)
class PedidoEntity(

    @Column(name = "codigo", nullable = false, unique = true, length = 8)
    override val businessKey: String = UUID.randomUUID().toString()
        .take(8)
        .uppercase(),

    @Column(nullable = false)
    val fecha: LocalDate,

    @Column(nullable = false)
    var enviado: Boolean = false,

    // -- Joins --

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "restaurante", nullable = false)
    val restaurante: RestauranteEntity,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer", nullable = false)
    val customer: CustomerEntity,

    @OneToMany(mappedBy = "pedido", fetch = FetchType.LAZY)
    val pedidosProductos: List<PedidoProductoEntity> = emptyList(),

): BusinessEntity()