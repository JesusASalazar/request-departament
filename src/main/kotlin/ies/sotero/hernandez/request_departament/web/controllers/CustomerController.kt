package ies.sotero.hernandez.request_departament.web.controllers

import ies.sotero.hernandez.request_departament.infrastructure.persistence.mapper.CustomerMapper
import ies.sotero.hernandez.request_departament.infrastructure.service.CustomerService
import ies.sotero.hernandez.request_departament.web.dto.CustomerReq
import ies.sotero.hernandez.request_departament.web.dto.CustomerRes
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
@RequestMapping("/api/v1/customers")
@PreAuthorize("hasRole('EMPLOYEE')")
class CustomerController(
    service: CustomerService,
    mapper: CustomerMapper
) : BusinessController<String, CustomerReq, CustomerRes, CustomerService, CustomerMapper>(service, mapper) {

    @GetMapping
    fun getAll(pageable: Pageable): ResponseEntity<*> =
        okAny(mapper.toResponse(service.getAll(pageable)))

    @GetMapping("/{email:.+}")
    fun getOne(@PathVariable email: String): ResponseEntity<CustomerRes> =
        ok(mapper.toResponse(service.get(email)))

    @PostMapping
    fun create(@Validated @RequestBody req: CustomerReq): ResponseEntity<CustomerRes> =
        created(mapper.toResponse(service.create(mapper.toEntity(req))))

    @PutMapping("/{email:.+}")
    fun update(
        @PathVariable email: String,
        @Validated @RequestBody req: CustomerReq
    ): ResponseEntity<CustomerRes> =
        ok(mapper.toResponse(service.update(email, mapper.toEntity(req))))

    @DeleteMapping("/{email:.+}")
    @PreAuthorize("hasRole('ADMIN')")
    fun delete(@PathVariable email: String): ResponseEntity<Void> {
        service.delete(email)
        return noContent()
    }
}
