package ies.sotero.hernandez.request_departament.infrastructure.auth

data class LoginRequest(
    val email: String,
    val password: String
)

data class LoginResponse(
    val token: String,
    val role: String,
    val expiresInHours: Long
)