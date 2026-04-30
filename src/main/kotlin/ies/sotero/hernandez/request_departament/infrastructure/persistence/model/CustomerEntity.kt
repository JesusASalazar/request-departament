package ies.sotero.hernandez.request_departament.infrastructure.persistence.model

import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.OneToMany
import jakarta.persistence.Table

@Entity
@Table(name = "customers")
class CustomerEntity(
    name: String,
    businessKey: String,
    phone: String,
    password: String,

    // -- Joins --

    @OneToMany(mappedBy = "customer", fetch = FetchType.LAZY)
    val pedidos: List<PedidoEntity> = emptyList()

) : PersonEntity(name, businessKey, phone, password)
