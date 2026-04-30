package ies.sotero.hernandez.request_departament.infrastructure.persistence.repository

import ies.sotero.hernandez.request_departament.infrastructure.persistence.model.BusinessEntity
import jakarta.transaction.Transactional
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.repository.NoRepositoryBean
import java.util.Optional

@NoRepositoryBean
interface BusinessRepository<E: BusinessEntity, BK: String>: JpaRepository<E, Long> {
    fun findByBusinessKey(businessKey: BK): Optional<E>
    fun existsByBusinessKey(businessKey: BK): Boolean
    @Transactional
    fun deleteByBusinessKey(businessKey: BK)
}