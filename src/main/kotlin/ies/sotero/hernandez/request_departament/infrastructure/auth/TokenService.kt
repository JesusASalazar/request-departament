package ies.sotero.hernandez.request_departament.infrastructure.auth

import ies.sotero.hernandez.request_departament.config.jwt.JwtProperties
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.security.oauth2.jose.jws.MacAlgorithm
import org.springframework.security.oauth2.jwt.JwsHeader
import org.springframework.security.oauth2.jwt.JwtClaimsSet
import org.springframework.security.oauth2.jwt.JwtEncoder
import org.springframework.security.oauth2.jwt.JwtEncoderParameters
import org.springframework.stereotype.Service
import java.time.Instant
import java.time.temporal.ChronoUnit

@Service
class TokenService(
    private val jwtEncoder: JwtEncoder,
    private val jwtProperties: JwtProperties
) {

    fun generateToken(userDetails: UserDetails): String {
        val now    = Instant.now()
        val expiry = now.plus(jwtProperties.expirationHours, ChronoUnit.HOURS)

        val claims = JwtClaimsSet.builder()
            .issuer("res-book")
            .issuedAt(now)
            .expiresAt(expiry)
            .subject(userDetails.username)  // email (businessKey)
            .claim("roles", userDetails.authorities.map { it.authority })
            .build()

        val header = JwsHeader.with(MacAlgorithm.HS256).build()
        return jwtEncoder.encode(JwtEncoderParameters.from(header, claims)).tokenValue
    }
}