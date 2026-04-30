package ies.sotero.hernandez.request_departament.infrastructure.persistence.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Index
import jakarta.persistence.Inheritance
import jakarta.persistence.InheritanceType
import jakarta.persistence.Table

@Entity
@Table(
    name = "persons",
    indexes = [
        Index(name = "person_email_idx", columnList = "email", unique = true),
        Index(name = "person_phone_idx", columnList = "phone", unique = false)
    ]
)
@Inheritance(strategy = InheritanceType.JOINED)
abstract class PersonEntity(

    @Column(nullable = false, length = 25)
    var name: String,

    @Column(name = "email", nullable = false, unique = true)
    override val businessKey: String,

    @Column(nullable = false, length = 15)
    var phone: String,

    @Column(name = "psswd", nullable = false)
    var password: String

) : BusinessEntity()
