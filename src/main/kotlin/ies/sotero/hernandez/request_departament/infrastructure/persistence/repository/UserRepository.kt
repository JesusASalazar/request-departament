package ies.sotero.hernandez.request_departament.infrastructure.persistence.repository

import ies.sotero.hernandez.request_departament.infrastructure.persistence.model.UserEntity
import ies.sotero.hernandez.request_departament.shared.Role
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable

interface UserRepository : BusinessRepository<UserEntity, String> {
    fun findAllByRole(role: Role, pageable: Pageable): Page<UserEntity>
    fun countByRole(role: Role): Long
}
