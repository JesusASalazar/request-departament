package ies.sotero.hernandez.request_departament.infrastructure.persistence.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.OneToMany
import jakarta.persistence.Table
import jakarta.persistence.Index

@Entity
@Table(
    name = "categorias",
    indexes = [
        Index(name = "categoria_nombre_idx", columnList = "nombre", unique = true)
    ]
)
class CategoriaEntity (
    @Column(name = "nombre", nullable = false, unique = true, length = 45)
    override val businessKey: String,

    @Column(length = 200)
    var descripcion: String,

    // -- Joins --

    @OneToMany(mappedBy = "categoria", fetch = FetchType.LAZY)
    val productos: List<ProductoEntity> = emptyList()
): BusinessEntity()