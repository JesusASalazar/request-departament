package ies.sotero.hernandez.request_departament.infrastructure.service

import ies.sotero.hernandez.request_departament.infrastructure.persistence.model.ProductoEntity
import ies.sotero.hernandez.request_departament.infrastructure.persistence.repository.ProductoRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class ProductoService(
    repository: ProductoRepository
) : BusinessService<ProductoEntity, String, ProductoRepository>(repository) {

    @Transactional
    override fun create(request: ProductoEntity): ProductoEntity {
        throwIfExists(request.businessKey)
        return save(request)
    }

    @Transactional
    override fun update(businessKey: String, request: ProductoEntity): ProductoEntity {
        val existing = get(businessKey)
        existing.descripcion = request.descripcion
        existing.peso        = request.peso
        existing.stock       = request.stock
        return save(existing)
    }

    // Ajuste de stock con lock pesimista (heredado de ProductoRepository)
    @Transactional
    fun adjustStock(businessKey: String, delta: Int): ProductoEntity {
        val producto = get(businessKey)
        val newStock = producto.stock + delta
        require(newStock >= 0) { "Insufficient stock for producto: $businessKey" }
        producto.stock = newStock
        return save(producto)
    }
}
