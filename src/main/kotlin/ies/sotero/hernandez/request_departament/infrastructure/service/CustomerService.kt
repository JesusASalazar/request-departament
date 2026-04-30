package ies.sotero.hernandez.request_departament.infrastructure.service

import ies.sotero.hernandez.request_departament.infrastructure.persistence.model.CustomerEntity
import ies.sotero.hernandez.request_departament.infrastructure.persistence.repository.CustomerRepository
import ies.sotero.hernandez.request_departament.infrastructure.persistence.repository.PersonRepository
import jakarta.persistence.EntityExistsException
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class CustomerService(
    repository: CustomerRepository,
    private val passwordEncoder: PasswordEncoder
) : BusinessService<CustomerEntity, String, CustomerRepository>(repository) {

    @Transactional
    override fun create(request: CustomerEntity): CustomerEntity {
        throwIfExists(request.businessKey)
        request.password = passwordEncoder.encode(request.password)
            ?: throw IllegalStateException("Password cannot be null")
        return save(request)
    }

    @Transactional
    override fun update(businessKey: String, request: CustomerEntity): CustomerEntity =
        get(businessKey)
            .also {
                it.name = request.name
                it.phone = request.phone
                if (request.password.isNotBlank())
                    it.password = passwordEncoder.encode(request.password)
                        ?: throw IllegalStateException("Password cannot be null")
            }.let { save(it) }
}
