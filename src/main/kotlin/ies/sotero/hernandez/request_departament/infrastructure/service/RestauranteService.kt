package ies.sotero.hernandez.request_departament.infrastructure.service

import ies.sotero.hernandez.request_departament.infrastructure.persistence.model.RestauranteEntity
import ies.sotero.hernandez.request_departament.infrastructure.persistence.repository.RestauranteRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class RestauranteService(
    repository: RestauranteRepository
) : BusinessService<RestauranteEntity, String, RestauranteRepository>(repository) {

    @Transactional
    override fun create(request: RestauranteEntity): RestauranteEntity {
        throwIfExists(request.businessKey)
        return save(request)
    }

    @Transactional
    override fun update(businessKey: String, request: RestauranteEntity): RestauranteEntity {
        val existing = get(businessKey)
        existing.clave    = request.clave
        existing.pais     = request.pais
        existing.cp       = request.cp
        existing.ciudad   = request.ciudad
        existing.direccion = request.direccion
        return save(existing)
    }
}
