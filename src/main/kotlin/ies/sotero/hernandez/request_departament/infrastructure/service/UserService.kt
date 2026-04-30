package ies.sotero.hernandez.request_departament.infrastructure.service

import ies.sotero.hernandez.request_departament.infrastructure.persistence.model.UserEntity
import ies.sotero.hernandez.request_departament.infrastructure.persistence.repository.PersonRepository
import ies.sotero.hernandez.request_departament.infrastructure.persistence.repository.UserRepository
import ies.sotero.hernandez.request_departament.shared.Role
import jakarta.persistence.EntityExistsException
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class UserService(
    repository: UserRepository,
    private val personRepository: PersonRepository,
    private val passwordEncoder: PasswordEncoder
) : BusinessService<UserEntity, String, UserRepository>(repository) {

    @Transactional
    override fun create(request: UserEntity): UserEntity {
        throwIfExists(request.businessKey)
        request.password = passwordEncoder.encode(request.password)
            ?: throw IllegalStateException("Password cannot be null")
        return save(request)
    }

    @Transactional
    override fun update(businessKey: String, request: UserEntity): UserEntity =
        get(businessKey)
            .also {
                it.name = request.name
                it.role = request.role
                it.phone = request.phone
                if (request.password.isNotBlank())
                    it.password = passwordEncoder.encode(request.password)
                        ?: throw IllegalStateException("Password cannot be null")
            }.let { save(it) }

    fun findAllByRole(role: Role, pageable: Pageable): Page<UserEntity> =
        repository.findAllByRole(role, pageable)

    fun countByRole(role: Role): Long =
        repository.countByRole(role)
}
