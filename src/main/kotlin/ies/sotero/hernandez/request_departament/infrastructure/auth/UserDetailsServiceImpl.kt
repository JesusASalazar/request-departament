package ies.sotero.hernandez.request_departament.infrastructure.auth

import ies.sotero.hernandez.request_departament.infrastructure.persistence.model.CustomerEntity
import ies.sotero.hernandez.request_departament.infrastructure.persistence.model.UserEntity
import ies.sotero.hernandez.request_departament.infrastructure.persistence.repository.PersonRepository
import ies.sotero.hernandez.request_departament.shared.Role
import org.springframework.security.core.authority.SimpleGrantedAuthority
import org.springframework.security.core.userdetails.User
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.security.core.userdetails.UserDetailsService
import org.springframework.security.core.userdetails.UsernameNotFoundException
import org.springframework.stereotype.Service

@Service
class UserDetailsServiceImpl(
    private val repo: PersonRepository
) : UserDetailsService {

    override fun loadUserByUsername(email: String): UserDetails {
        return repo.findByBusinessKey(email)
            .map { person ->
                val authority = when (person) {
                    is UserEntity     -> SimpleGrantedAuthority(person.role.name)
                    is CustomerEntity -> SimpleGrantedAuthority(Role.CUSTOMER_ROLE)
                    else              -> throw IllegalStateException("Unknown PersonEntity subtype for: $email")
                }
                User.builder()
                    .username(person.businessKey)
                    .password(person.password)
                    .authorities(authority)
                    .build()
            }
            .orElseThrow { UsernameNotFoundException("User not found: $email") }
    }
}
