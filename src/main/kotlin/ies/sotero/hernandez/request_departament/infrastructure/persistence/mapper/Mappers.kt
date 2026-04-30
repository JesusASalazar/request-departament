package ies.sotero.hernandez.request_departament.infrastructure.persistence.mapper

import ies.sotero.hernandez.request_departament.infrastructure.persistence.model.BusinessEntity
import ies.sotero.hernandez.request_departament.web.PageResponse
import org.springframework.data.domain.Page

abstract class ReadMapper<E: Any, RESP: Any> {

    abstract fun toResponse(entity: E): RESP
    fun toResponse(list: List<E>): List<RESP> =
        list.map { toResponse(it) }
    fun toResponse(page: Page<E>): PageResponse<RESP> =
        PageResponse.of(page.map { toResponse(it) })
}

abstract class BusinessMapper<E: BusinessEntity, REQ, RESP: Any> : ReadMapper<E, RESP>() {
    abstract fun toEntity(request: REQ): E
    fun toEntity(list: List<REQ>): List<E> = list.map { toEntity(it) }
}