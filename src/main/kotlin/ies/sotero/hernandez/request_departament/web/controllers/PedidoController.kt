package ies.sotero.hernandez.request_departament.web.controllers

import ies.sotero.hernandez.request_departament.infrastructure.persistence.mapper.PedidoMapper
import ies.sotero.hernandez.request_departament.infrastructure.persistence.model.PedidoProductoEntity
import ies.sotero.hernandez.request_departament.infrastructure.service.PedidoService
import ies.sotero.hernandez.request_departament.web.dto.AddLineItemReq
import ies.sotero.hernandez.request_departament.web.dto.LineItemRes
import ies.sotero.hernandez.request_departament.web.dto.PedidoEstadoReq
import ies.sotero.hernandez.request_departament.web.dto.PedidoReq
import ies.sotero.hernandez.request_departament.web.dto.PedidoRes
import ies.sotero.hernandez.request_departament.web.dto.UpdateUnidadesReq
import org.springframework.data.domain.Pageable
import org.springframework.http.ResponseEntity
import org.springframework.security.access.prepost.PreAuthorize
import org.springframework.validation.annotation.Validated
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1/pedidos")
@PreAuthorize("hasRole('EMPLOYEE')")
class PedidoController(
    service: PedidoService,
    mapper: PedidoMapper
) : BusinessController<String, PedidoReq, PedidoRes, PedidoService, PedidoMapper>(service, mapper) {

    // -- CRUD --

    @GetMapping
    fun getAll(
        pageable: Pageable,
        @RequestParam customerEmail: String?     = null,
        @RequestParam restauranteCorreo: String? = null
    ): ResponseEntity<*> = when {
        customerEmail     != null -> okAny(mapper.toResponse(service.findByCustomer(customerEmail, pageable)))
        restauranteCorreo != null -> okAny(mapper.toResponse(service.findByRestaurante(restauranteCorreo, pageable)))
        else                      -> okAny(mapper.toResponse(service.getAll(pageable)))
    }

    @GetMapping("/{codigo}")
    fun getOne(@PathVariable codigo: String): ResponseEntity<PedidoRes> =
        ok(mapper.toResponse(service.get(codigo)))

    @PostMapping
    fun create(@Validated @RequestBody req: PedidoReq): ResponseEntity<PedidoRes> =
        created(mapper.toResponse(service.create(mapper.toEntity(req))))

    @PutMapping("/{codigo}/estado")
    fun updateEstado(
        @PathVariable codigo: String,
        @Validated @RequestBody req: PedidoEstadoReq
    ): ResponseEntity<PedidoRes> {
        val pedido = service.get(codigo)
        pedido.enviado = req.enviado
        return ok(mapper.toResponse(service.update(codigo, pedido)))
    }

    @DeleteMapping("/{codigo}")
    @PreAuthorize("hasRole('ADMIN')")
    fun delete(@PathVariable codigo: String): ResponseEntity<Void> {
        service.delete(codigo)
        return noContent()
    }

    // -- Líneas de pedido --

    @GetMapping("/{codigo}/productos")
    fun getProductos(@PathVariable codigo: String): ResponseEntity<List<LineItemRes>> =
        okAny(service.getProductos(codigo).map { it.toLineItemRes() })

    @PostMapping("/{codigo}/productos")
    fun addProducto(
        @PathVariable codigo: String,
        @Validated @RequestBody req: AddLineItemReq
    ): ResponseEntity<LineItemRes> =
        okAny(service.addProducto(codigo, req.nombreProducto, req.unidades).toLineItemRes())

    @PutMapping("/{codigo}/productos/{nombre}")
    fun updateUnidades(
        @PathVariable codigo: String,
        @PathVariable nombre: String,
        @Validated @RequestBody req: UpdateUnidadesReq
    ): ResponseEntity<LineItemRes> =
        okAny(service.updateUnidades(codigo, nombre, req.unidades).toLineItemRes())

    @DeleteMapping("/{codigo}/productos/{nombre}")
    fun removeProducto(
        @PathVariable codigo: String,
        @PathVariable nombre: String
    ): ResponseEntity<Void> {
        service.removeProducto(codigo, nombre)
        return noContent()
    }

    private fun PedidoProductoEntity.toLineItemRes() =
        LineItemRes(nombreProducto = producto.businessKey, unidades = unidades)
}
