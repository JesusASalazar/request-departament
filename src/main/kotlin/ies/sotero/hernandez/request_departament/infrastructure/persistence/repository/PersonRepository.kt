package ies.sotero.hernandez.request_departament.infrastructure.persistence.repository

import ies.sotero.hernandez.request_departament.infrastructure.persistence.model.PersonEntity

// Repositorio base polimórfico: usado por auth para cargar cualquier persona por email
interface PersonRepository : BusinessRepository<PersonEntity, String> {
    fun existsByPhone(phone: String): Boolean
}
