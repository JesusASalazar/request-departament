package ies.sotero.hernandez.request_departament.infrastructure.service

import ies.sotero.hernandez.request_departament.infrastructure.persistence.model.BusinessEntity
import ies.sotero.hernandez.request_departament.infrastructure.persistence.repository.BusinessRepository
import jakarta.persistence.EntityExistsException
import jakarta.persistence.EntityNotFoundException
import org.springframework.data.domain.Page
import org.springframework.transaction.annotation.Transactional
import org.springframework.data.domain.Pageable
import java.util.Optional

@Transactional(readOnly = true)
abstract class BusinessService <
        E   : BusinessEntity, BK: String,
        R   : BusinessRepository<E, BK>
> (
    protected val repository: R,
) {

    // --- Consulta ---

    fun getAll(pageable: Pageable): Page<E> =
        repository.findAll(pageable)

    fun get(businessKey: BK): E =
        find(businessKey)
            .or { throwNotFound(businessKey) }
            .get()

    protected final fun find(businessKey: BK): Optional<E> =
        repository.findByBusinessKey(businessKey)

    fun exists(businessKey: BK): Boolean =
        repository.existsByBusinessKey(businessKey)

    final fun count(): Long = repository.count()

    // --- Escritura ---

    abstract fun create(request: E): E
    abstract fun update(businessKey: BK, request: E): E

    @Transactional
    protected fun save(entity: E): E =
        repository.save(entity)

    @Transactional
    fun delete(businessKey: BK) {
        throwIfNotFound(businessKey)
        repository.deleteByBusinessKey(businessKey)
    }

    // --- Utilidades ---
    protected final fun throwIfExists(businessKey: BK) {
        if (exists(businessKey))
            throwExists(businessKey)
    }

    protected final fun throwExists(businessKey: BK) {
            throw EntityExistsException("${name()}: $businessKey already exists")
    }

    protected final fun throwIfNotFound(businessKey: BK) {
        if (!exists(businessKey))
            throwNotFound(businessKey)
    }

    protected final fun throwNotFound(businessKey: BK): Nothing =
        throw EntityNotFoundException("${name()}: $businessKey not found")

    private final fun name(): String = this::class.simpleName ?: "Entity"
}