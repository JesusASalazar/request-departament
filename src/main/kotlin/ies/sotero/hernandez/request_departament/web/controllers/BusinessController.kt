package ies.sotero.hernandez.request_departament.web.controllers

import ies.sotero.hernandez.request_departament.infrastructure.persistence.mapper.BusinessMapper
import ies.sotero.hernandez.request_departament.infrastructure.service.BusinessService
import ies.sotero.hernandez.request_departament.web.dto.PageResponse
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity

abstract class BusinessController <
    BK: String, REQ, RESP : Any,
    S   : BusinessService<*, BK, *>,
    MAP : BusinessMapper<*, REQ, RESP>
>(
    protected val service: S,
    protected val mapper: MAP
) {
    // --- Respuestas HTTP base ---

    protected fun ok(body: RESP): ResponseEntity<RESP> =
        ResponseEntity.ok(body)

    protected fun ok(page: PageResponse<RESP>): ResponseEntity<PageResponse<RESP>> =
        ResponseEntity.ok(page)

    protected fun <T: Any> okAny(resp: T): ResponseEntity<T> = ResponseEntity.ok(resp)

    protected fun created(body: RESP): ResponseEntity<RESP> =
        ResponseEntity.status(HttpStatus.CREATED).body(body)

    protected fun noContent(): ResponseEntity<Void> =
        ResponseEntity.noContent().build()
}