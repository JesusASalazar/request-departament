package ies.sotero.hernandez.request_departament.infrastructure.persistence.model

import jakarta.persistence.*

@Entity
@Table(
    name = "restaurantes",
    indexes = [
        Index(name = "restaurante_correo_idx", columnList = "correo", unique = true)
    ]
)
class RestauranteEntity(

    @Column(name = "correo", nullable = false, length = 90, unique = true)
    override val businessKey: String,

    @Column(nullable = false, length = 45)
    var clave: String,

    @Column(nullable = false, length = 45)
    var pais: String,

    @Column(nullable = false)
    var cp: Int,

    @Column(nullable = false, length = 45)
    var ciudad: String,

    @Column(nullable = false, length = 200)
    var direccion: String,

    // -- Joins --

    @OneToMany(mappedBy = "restaurante", fetch = FetchType.LAZY)
    val pedidos: List<PedidoEntity> = emptyList()
): BusinessEntity()