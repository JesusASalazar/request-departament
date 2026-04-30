package ies.sotero.hernandez.request_departament.infrastructure.service

import ies.sotero.hernandez.request_departament.infrastructure.persistence.model.CategoriaEntity
import ies.sotero.hernandez.request_departament.infrastructure.persistence.repository.CategoriaRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class CategoriaService(
    repository: CategoriaRepository
) : BusinessService<CategoriaEntity, String, CategoriaRepository>(repository) {

    @Transactional
    override fun create(request: CategoriaEntity): CategoriaEntity {
        throwIfExists(request.businessKey)
        return save(request)
    }

    @Transactional
    override fun update(businessKey: String, request: CategoriaEntity): CategoriaEntity =
        get(businessKey)
            .also {
                it.descripcion = request.descripcion
            }.let{ save(it) }
}
