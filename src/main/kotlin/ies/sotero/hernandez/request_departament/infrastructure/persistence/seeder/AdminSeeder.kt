package ies.sotero.hernandez.request_departament.infrastructure.persistence.seeder

import ies.sotero.hernandez.request_departament.infrastructure.persistence.model.UserEntity
import ies.sotero.hernandez.request_departament.infrastructure.persistence.repository.UserRepository
import ies.sotero.hernandez.request_departament.shared.Role
import org.springframework.boot.ApplicationArguments
import org.springframework.boot.ApplicationRunner
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Component

@Component
class AdminSeeder(
    private val userRepository: UserRepository,
    private val passwordEncoder: PasswordEncoder
) : ApplicationRunner {

    override fun run(args: ApplicationArguments) {
        if (!userRepository.existsByBusinessKey("admin.example@resbook.com")) {
            userRepository.save(
                UserEntity(
                    name        = "Jesus Alejandro",
                    businessKey = "admin.example@resbook.com",
                    phone       = "123456789",
                    password    = passwordEncoder.encode("jesusgomita") ?: error("Error encoding password"),
                    role        = Role.ADMIN
                )
            )
        }
    }
}