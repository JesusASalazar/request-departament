package ies.sotero.hernandez.request_departament.config

import ies.sotero.hernandez.request_departament.infrastructure.auth.UserDetailsServiceImpl
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.http.HttpMethod
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.authentication.ProviderManager
import org.springframework.security.authentication.dao.DaoAuthenticationProvider
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity
import org.springframework.security.config.http.SessionCreationPolicy
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.security.oauth2.jwt.JwtDecoder
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter
import org.springframework.security.web.SecurityFilterChain
import org.springframework.security.config.annotation.web.invoke
import org.springframework.security.oauth2.server.resource.web.BearerTokenAuthenticationEntryPoint
import org.springframework.web.cors.CorsConfigurationSource


@Configuration
@EnableWebSecurity
@EnableMethodSecurity
class SecurityConfig(
    private val userDetailsService: UserDetailsServiceImpl,
    private val jwtConverter: JwtAuthenticationConverter,
    private val corsConfigurationSource: CorsConfigurationSource
) {

    @Bean
    fun passwordEncoder(): PasswordEncoder = BCryptPasswordEncoder()

    @Bean
    fun authenticationManager(): AuthenticationManager =
        ProviderManager(
            DaoAuthenticationProvider(userDetailsService).apply {
                setPasswordEncoder(passwordEncoder())
            }
        )

    @Bean
    fun securityFilterChain(http: HttpSecurity, jwtDecoder: JwtDecoder): SecurityFilterChain{
        http {
            cors {
                configurationSource = corsConfigurationSource
            }
            csrf { disable() }
            sessionManagement {
                sessionCreationPolicy = SessionCreationPolicy.STATELESS
            }
            authorizeHttpRequests {
                // Swagger UI
                authorize("/swagger-ui.html", permitAll)
                authorize("/swagger-ui/**",   permitAll)
                authorize("/v3/api-docs/**",  permitAll)
                // Endpoints publicos consumidos por Booking
                authorize(HttpMethod.POST, "/api/v1/reservations",          permitAll)
                authorize(HttpMethod.PUT,  "/api/v1/reservations/cancel/**", permitAll)
                // Endpoint publico consumido por Backoffice
                authorize(HttpMethod.POST, "/api/v1/auth/login",             permitAll)
                // Todo lo demás requiere autenticación
                authorize(anyRequest, authenticated)
            }
            oauth2ResourceServer {
                jwt {
                    this.jwtDecoder = jwtDecoder
                    this.jwtAuthenticationConverter = jwtConverter
                }
            }
        }

        return http.build()
    }
}