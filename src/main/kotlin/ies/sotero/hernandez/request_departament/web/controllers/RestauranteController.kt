package ies.sotero.hernandez.request_departament.web.controllers

import ies.sotero.hernandez.request_departament.infrastructure.persistence.mapper.RestauranteMapper
import ies.sotero.hernandez.request_departament.infrastructure.service.RestauranteService
import ies.sotero.hernandez.request_departament.web.dto.RestauranteReq
import ies.sotero.hernandez.request_departament.web.dto.RestauranteRes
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
@RequestMapping("/api/v1/restaurantes")
@PreAuthorize("hasRole('EMPLOYEE')")
class RestauranteController(
    service: RestauranteService,
    mapper: RestauranteMapper
) : BusinessController<String, RestauranteReq, RestauranteRes, RestauranteService, RestauranteMapper>(service, mapper) {

    @GetMapping
    fun getAll(pageable: Pageable): ResponseEntity<*> =
        okAny(mapper.toResponse(service.getAll(pageable)))

    @GetMapping("/{correo:.+}")
    fun getOne(@PathVariable correo: String): ResponseEntity<RestauranteRes> =
        ok(mapper.toResponse(service.get(correo)))

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    fun create(@Validated @RequestBody req: RestauranteReq): ResponseEntity<RestauranteRes> =
        created(mapper.toResponse(service.create(mapper.toEntity(req))))

    @PutMapping("/{correo:.+}")
    @PreAuthorize("hasRole('ADMIN')")
    fun update(
        @PathVariable correo: String,
        @Validated @RequestBody req: RestauranteReq
    ): ResponseEntity<RestauranteRes> =
        ok(mapper.toResponse(service.update(correo, mapper.toEntity(req))))

    @DeleteMapping("/{correo:.+}")
    @PreAuthorize("hasRole('ADMIN')")
    fun delete(@PathVariable correo: String): ResponseEntity<Void> {
        service.delete(correo)
        return noContent()
    }
}
