package ies.sotero.hernandez.request_departament.web.dto

import org.springframework.data.domain.Page

data class PageResponse<T: Any>(
    val content: List<T>,
    val page: Int,
    val size: Int,
    val totalElements: Long,
    val totalPages: Int,
    val first: Boolean,
    val last: Boolean
) {
    companion object {
        fun <T: Any> of(page: Page<T>): PageResponse<T> =
            PageResponse(
                content       = page.content,
                page          = page.number,
                size          = page.size,
                totalElements = page.totalElements,
                totalPages    = page.totalPages,
                first         = page.isFirst,
                last          = page.isLast
            )
    }
}