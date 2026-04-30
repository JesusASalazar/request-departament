package ies.sotero.hernandez.request_departament.web.controllers

import ies.sotero.hernandez.request_departament.infrastructure.persistence.mapper.ProductoMapper
import ies.sotero.hernandez.request_departament.infrastructure.service.ProductoService
import ies.sotero.hernandez.request_departament.web.dto.ProductoReq
import ies.sotero.hernandez.request_departament.web.dto.ProductoRes
import org.springframework.data.domain.Pageable
import org.springframework.http.ResponseEntity
import org.springframework.security.access.prepost.PreAuthorize
import org.springframework.validation.annotation.Validated
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1/productos")
@PreAuthorize("hasRole('EMPLOYEE')")
class ProductoController(
    service: ProductoService,
    mapper: ProductoMapper
) : BusinessController<String, ProductoReq, ProductoRes, ProductoService, ProductoMapper>(service, mapper) {

    @GetMapping
    fun getAll(pageable: Pageable): ResponseEntity<*> =
        okAny(mapper.toResponse(service.getAll(pageable)))

    @GetMapping("/{nombre}")
    fun getOne(@PathVariable nombre: String): ResponseEntity<ProductoRes> =
        ok(mapper.toResponse(service.get(nombre)))

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    fun create(@Validated @RequestBody req: ProductoReq): ResponseEntity<ProductoRes> =
        created(mapper.toResponse(service.create(mapper.toEntity(req))))

    @PutMapping("/{nombre}")
    @PreAuthorize("hasRole('ADMIN')")
    fun update(
        @PathVariable nombre: String,
        @Validated @RequestBody req: ProductoReq
    ): ResponseEntity<ProductoRes> =
        ok(mapper.toResponse(service.update(nombre, mapper.toEntity(req))))

    @DeleteMapping("/{nombre}")
    @PreAuthorize("hasRole('ADMIN')")
    fun delete(@PathVariable nombre: String): ResponseEntity<Void> {
        service.delete(nombre)
        return noContent()
    }
}
