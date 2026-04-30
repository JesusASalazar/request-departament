package ies.sotero.hernandez.request_departament.web.dto

import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Pattern
import jakarta.validation.constraints.Size

interface CustomerDTO {
    val name: String
    val email: String
    val phone: String
}

data class CustomerRes(
    override val name: String,
    override val email: String,
    override val phone: String
) : CustomerDTO

data class CustomerReq(
    @field:NotBlank
    @field:Size(min = 2, max = 25)
    override val name: String,

    @field:NotBlank
    @field:Email
    override val email: String,

    @field:NotBlank
    @field:Pattern(regexp = "^\\+?[0-9]{7,15}$", message = "Formato de teléfono inválido")
    override val phone: String,

    @field:NotBlank
    @field:Size(min = 8, message = "La contraseña debe tener al menos 8 caracteres")
    val password: String
) : CustomerDTO
