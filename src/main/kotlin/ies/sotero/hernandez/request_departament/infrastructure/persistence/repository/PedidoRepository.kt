package ies.sotero.hernandez.request_departament.infrastructure.persistence.repository

import ies.sotero.hernandez.request_departament.infrastructure.persistence.model.CustomerEntity
import ies.sotero.hernandez.request_departament.infrastructure.persistence.model.PedidoEntity
import ies.sotero.hernandez.request_departament.infrastructure.persistence.model.RestauranteEntity
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable

interface PedidoRepository : BusinessRepository<PedidoEntity, String> {
    // --- Por cliente ---
    fun findByCustomer(customer: CustomerEntity, pageable: Pageable): Page<PedidoEntity>
    fun countByCustomer(customer: CustomerEntity): Long

    // --- Por restaurante ---
    fun findByRestaurante(restaurante: RestauranteEntity, pageable: Pageable): Page<PedidoEntity>
    fun countByRestaurante(restaurante: RestauranteEntity): Long
}
