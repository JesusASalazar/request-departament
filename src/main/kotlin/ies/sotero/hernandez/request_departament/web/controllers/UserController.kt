package ies.sotero.hernandez.request_departament.web.controllers

import ies.sotero.hernandez.request_departament.infrastructure.persistence.mapper.UserMapper
import ies.sotero.hernandez.request_departament.infrastructure.service.UserService
import ies.sotero.hernandez.request_departament.shared.Role
import ies.sotero.hernandez.request_departament.web.dto.UserReq
import ies.sotero.hernandez.request_departament.web.dto.UserRes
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
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1/users")
@PreAuthorize("hasRole('ADMIN')")
class UserController(
    service: UserService,
    mapper: UserMapper
) : BusinessController<String, UserReq, UserRes, UserService, UserMapper>(service, mapper) {

    @GetMapping
    fun getAll(
        pageable: Pageable,
        @RequestParam role: Role? = null
    ): ResponseEntity<*> = when (role) {
        null -> okAny(mapper.toResponse(service.getAll(pageable)))
        else -> okAny(mapper.toResponse(service.findAllByRole(role, pageable)))
    }

    @GetMapping("/{email:.+}")
    fun getOne(@PathVariable email: String): ResponseEntity<UserRes> =
        ok(mapper.toResponse(service.get(email)))

    @PostMapping
    fun create(@Validated @RequestBody req: UserReq): ResponseEntity<UserRes> =
        created(mapper.toResponse(service.create(mapper.toEntity(req))))

    @PutMapping("/{email:.+}")
    fun update(
        @PathVariable email: String,
        @Validated @RequestBody req: UserReq
    ): ResponseEntity<UserRes> =
        ok(mapper.toResponse(service.update(email, mapper.toEntity(req))))

    @DeleteMapping("/{email:.+}")
    fun delete(@PathVariable email: String): ResponseEntity<Void> {
        service.delete(email)
        return noContent()
    }
}
