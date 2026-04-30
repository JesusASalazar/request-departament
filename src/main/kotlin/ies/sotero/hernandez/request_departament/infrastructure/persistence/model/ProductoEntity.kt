package ies.sotero.hernandez.request_departament.infrastructure.persistence.model

import jakarta.persistence.*

@Entity
@Table(
    name = "productos",
    indexes = [
        Index(name = "producto_nombre_idx", columnList = "nombre", unique = true)
    ]
)
class ProductoEntity(
    @Column(name = "nombre", nullable = false, unique = true, length = 45)
    override val businessKey: String,

    @Column(length = 200)
    var descripcion: String,

    @Column(nullable = false)
    var peso: Double,

    @Column(nullable = false)
    var stock: Int,

    // -- Joins --

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "categoria", nullable = false)
    val categoria: CategoriaEntity,

    @OneToMany(mappedBy = "producto", fetch = FetchType.LAZY)
    val pedidosProductos: List<PedidoProductoEntity> = emptyList(),
): BusinessEntity()