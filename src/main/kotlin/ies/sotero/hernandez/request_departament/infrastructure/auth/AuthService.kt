package ies.sotero.hernandez.request_departament.infrastructure.auth

import ies.sotero.hernandez.request_departament.config.jwt.JwtProperties
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.stereotype.Service

@Service
class AuthService(
    private val authenticationManager: AuthenticationManager,
    private val tokenService: TokenService,
    private val jwtProperties: JwtProperties
) {

    fun login(request: LoginRequest): LoginResponse {
        val authentication = authenticationManager.authenticate(
            UsernamePasswordAuthenticationToken(request.email, request.password)
        )

        val userDetails = authentication.principal as UserDetails
        val token       = tokenService.generateToken(userDetails)
        val role        = userDetails.authorities.first().authority

        return LoginResponse(
            token          = token,
            role           = role.toString(),
            expiresInHours = jwtProperties.expirationHours
        )
    }
}