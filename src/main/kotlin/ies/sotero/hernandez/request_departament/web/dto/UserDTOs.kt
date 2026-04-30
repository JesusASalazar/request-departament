package ies.sotero.hernandez.request_departament.web.dto

import ies.sotero.hernandez.request_departament.shared.Role
import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Pattern
import jakarta.validation.constraints.Size

interface UserDTO {
    val name: String
    val email: String
    val phone: String
    val role: Role
}

data class UserRes(
    override val name: String,
    override val email: String,
    override val phone: String,
    override val role: Role
) : UserDTO

data class UserReq(
    @field:NotBlank
    @field:Size(min = 2, max = 25)
    override val name: String,

    @field:NotBlank
    @field:Email
    override val email: String,

    @field:NotBlank
    @field:Pattern(regexp = "^\\+?[0-9]{7,15}$", message = "Formato de teléfono inválido")
    override val phone: String,

    @field:NotNull
    override val role: Role,

    @field:NotBlank
    @field:Size(min = 8, message = "La contraseña debe tener al menos 8 caracteres")
    val password: String
) : UserDTO
