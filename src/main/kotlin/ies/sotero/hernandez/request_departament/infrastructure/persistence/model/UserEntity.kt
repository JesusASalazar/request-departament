package ies.sotero.hernandez.request_departament.infrastructure.persistence.model

import ies.sotero.hernandez.request_departament.shared.Role
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.Table

@Entity
@Table(name = "users")
class UserEntity(
    name: String,
    businessKey: String,
    phone: String,
    password: String,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var role: Role

) : PersonEntity(name, businessKey, phone, password)
