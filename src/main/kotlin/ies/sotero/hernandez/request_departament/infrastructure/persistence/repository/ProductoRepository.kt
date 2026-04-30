package ies.sotero.hernandez.request_departament.infrastructure.persistence.repository

import ies.sotero.hernandez.request_departament.infrastructure.persistence.model.ProductoEntity
import jakarta.persistence.LockModeType
import org.springframework.data.jpa.repository.Lock
import java.util.Optional

interface ProductoRepository: BusinessRepository<ProductoEntity, String> {
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    override fun findByBusinessKey(businessKey: String): Optional<ProductoEntity>
}