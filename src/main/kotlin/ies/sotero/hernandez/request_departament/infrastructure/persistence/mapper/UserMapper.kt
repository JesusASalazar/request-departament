package ies.sotero.hernandez.request_departament.infrastructure.persistence.mapper

import ies.sotero.hernandez.request_departament.infrastructure.persistence.model.UserEntity
import ies.sotero.hernandez.request_departament.web.dto.UserReq
import ies.sotero.hernandez.request_departament.web.dto.UserRes
import org.springframework.stereotype.Component

@Component
class UserMapper : BusinessMapper<UserEntity, UserReq, UserRes>() {

    override fun toResponse(entity: UserEntity): UserRes =
        UserRes(
            name  = entity.name,
            email = entity.businessKey,
            phone = entity.phone,
            role  = entity.role
        )

    override fun toEntity(request: UserReq): UserEntity =
        UserEntity(
            name        = request.name,
            businessKey = request.email,
            phone       = request.phone,
            password    = request.password,
            role        = request.role
        )
}
