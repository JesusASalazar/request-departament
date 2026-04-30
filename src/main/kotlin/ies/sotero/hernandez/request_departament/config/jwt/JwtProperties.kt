package ies.sotero.hernandez.request_departament.config.jwt

import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Component

@Component
class JwtProperties(
    @Value("\${jwt.secret}")
    val secret: String,
    @Value("\${jwt.expiration-hours}")
    val expirationHours: Long
)