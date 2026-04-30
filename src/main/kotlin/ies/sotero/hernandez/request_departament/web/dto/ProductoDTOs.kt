package ies.sotero.hernandez.request_departament.web.dto

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Positive
import jakarta.validation.constraints.PositiveOrZero
import jakarta.validation.constraints.Size

interface ProductoDTO {
    val nombre: String
    val descripcion: String
    val peso: Double
    val stock: Int
    val categoria: String
}

data class ProductoRes(
    override val nombre: String,
    override val descripcion: String,
    override val peso: Double,
    override val stock: Int,
    override val categoria: String
) : ProductoDTO

data class ProductoReq(
    @field:NotBlank
    @field:Size(max = 45)
    override val nombre: String,

    @field:NotBlank
    @field:Size(max = 200)
    override val descripcion: String,

    @field:NotNull
    @field:Positive(message = "El peso debe ser mayor que cero")
    override val peso: Double,

    @field:NotNull
    @field:PositiveOrZero(message = "El stock no puede ser negativo")
    override val stock: Int,

    @field:NotBlank
    @field:Size(max = 45)
    override val categoria: String
) : ProductoDTO
