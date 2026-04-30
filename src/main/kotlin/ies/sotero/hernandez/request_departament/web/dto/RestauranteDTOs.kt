package ies.sotero.hernandez.request_departament.web.dto

import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Positive
import jakarta.validation.constraints.Size

interface RestauranteDTO {
    val correo: String
    val pais: String
    val cp: Int
    val ciudad: String
    val direccion: String
}

data class RestauranteRes(
    override val correo: String,
    override val pais: String,
    override val cp: Int,
    override val ciudad: String,
    override val direccion: String
) : RestauranteDTO

data class RestauranteReq(
    @field:NotBlank
    @field:Email
    @field:Size(max = 90)
    override val correo: String,

    @field:NotBlank
    @field:Size(max = 45)
    override val pais: String,

    @field:NotNull
    @field:Positive
    override val cp: Int,

    @field:NotBlank
    @field:Size(max = 45)
    override val ciudad: String,

    @field:NotBlank
    @field:Size(max = 200)
    override val direccion: String,

    @field:NotBlank
    @field:Size(min = 8, max = 45)
    val clave: String
) : RestauranteDTO
