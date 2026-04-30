package ies.sotero.hernandez.request_departament.web.dto

import jakarta.validation.constraints.Email
import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import java.time.LocalDate

interface PedidoDTO {
    val fecha: LocalDate
    val customerEmail: String
    val restauranteCorreo: String
}

data class PedidoRes(
    val codigo: String,
    override val fecha: LocalDate,
    override val customerEmail: String,
    override val restauranteCorreo: String,
    val enviado: Boolean,
    val productos: List<LineItemRes>
) : PedidoDTO

data class PedidoReq(
    @field:NotNull
    override val fecha: LocalDate,

    @field:NotBlank
    @field:Email
    override val customerEmail: String,

    @field:NotBlank
    @field:Email
    override val restauranteCorreo: String
) : PedidoDTO

// Operación parcial: solo el estado puede actualizarse tras la creación
data class PedidoEstadoReq(
    @field:NotNull
    val enviado: Boolean
)

// --- DTOs de líneas de pedido (sin controller propio, embebidos en las operaciones de Pedido) ---

data class LineItemRes(
    val nombreProducto: String,
    val unidades: Int
)

data class AddLineItemReq(
    @field:NotBlank
    val nombreProducto: String,

    @field:NotNull
    @field:Min(1)
    val unidades: Int
)

data class UpdateUnidadesReq(
    @field:NotNull
    @field:Min(1)
    val unidades: Int
)
