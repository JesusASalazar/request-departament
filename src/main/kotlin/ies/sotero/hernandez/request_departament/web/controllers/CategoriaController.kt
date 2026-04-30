package ies.sotero.hernandez.request_departament.web.controllers

import ies.sotero.hernandez.request_departament.infrastructure.persistence.mapper.CategoriaMapper
import ies.sotero.hernandez.request_departament.infrastructure.service.CategoriaService
import ies.sotero.hernandez.request_departament.web.dto.CategoriaReq
import ies.sotero.hernandez.request_departament.web.dto.CategoriaRes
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
@RequestMapping("/api/v1/categorias")
@PreAuthorize("hasRole('EMPLOYEE')")
class CategoriaController(
    service: CategoriaService,
    mapper: CategoriaMapper
) : BusinessController<String, CategoriaReq, CategoriaRes, CategoriaService, CategoriaMapper>(service, mapper) {

    @GetMapping
    fun getAll(pageable: Pageable): ResponseEntity<*> =
        okAny(mapper.toResponse(service.getAll(pageable)))

    @GetMapping("/{nombre}")
    fun getOne(@PathVariable nombre: String): ResponseEntity<CategoriaRes> =
        ok(mapper.toResponse(service.get(nombre)))

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    fun create(@Validated @RequestBody req: CategoriaReq): ResponseEntity<CategoriaRes> =
        created(mapper.toResponse(service.create(mapper.toEntity(req))))

    @PutMapping("/{nombre}")
    @PreAuthorize("hasRole('ADMIN')")
    fun update(
        @PathVariable nombre: String,
        @Validated @RequestBody req: CategoriaReq
    ): ResponseEntity<CategoriaRes> =
        ok(mapper.toResponse(service.update(nombre, mapper.toEntity(req))))

    @DeleteMapping("/{nombre}")
    @PreAuthorize("hasRole('ADMIN')")
    fun delete(@PathVariable nombre: String): ResponseEntity<Void> {
        service.delete(nombre)
        return noContent()
    }
}
