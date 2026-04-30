package ies.sotero.hernandez.request_departament.web.dto

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size

interface CategoriaDTO {
    val nombre: String
    val descripcion: String
}

data class CategoriaRes(
    override val nombre: String,
    override val descripcion: String
) : CategoriaDTO

data class CategoriaReq(
    @field:NotBlank
    @field:Size(max = 45)
    override val nombre: String,

    @field:NotBlank
    @field:Size(max = 200)
    override val descripcion: String
) : CategoriaDTO
