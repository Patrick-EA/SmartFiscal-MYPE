package com.facturafacil.facturafacil.controller;

import com.facturafacil.facturafacil.model.*;
import com.facturafacil.facturafacil.service.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@Tag(name = "Facturación Electrónica", description = "Endpoints principales del sistema SmartFiscal-MYPE")
public class FacturacionController {

    private final FacturacionService facturacion;
    private final ReporteService reportes;
    private final ConsultaService consultas;

    public FacturacionController(FacturacionService facturacion, ReporteService reportes, ConsultaService consultas) {
        this.facturacion = facturacion;
        this.reportes = reportes;
        this.consultas = consultas;
    }

    @GetMapping("/catalogos")
    @Operation(summary = "Listar catálogos", description = "Obtiene empresas, clientes, productos, series y tipos de impuesto.")
    public Map<String, Object> catalogos() {
        return consultas.catalogos();
    }

    @GetMapping("/comprobantes")
    @Operation(summary = "Listar comprobantes", description = "Devuelve todos los comprobantes emitidos.")
    public List<ComprobantePago> listar() {
        return consultas.listar();
    }

    @GetMapping("/comprobantes/{id}/detalles")
    @Operation(summary = "Consultar detalles de impuestos", description = "Muestra el cálculo aplicado mediante el patrón Strategy (IGV / Sin IGV).")
    public List<DetalleImpuesto> detalles(@PathVariable Long id) {
        return consultas.detalles(id);
    }

    @PostMapping("/comprobantes")
    @Operation(
        summary = "Emitir comprobante (Patrones Factory y Strategy)",
        description = "Crea una Factura o Boleta usando ComprobanteFactory y calcula sus impuestos con CalculoImpuesto."
    )
    public ComprobantePago emitir(@RequestBody FacturacionService.Emision solicitud) {
        return facturacion.emitir(solicitud);
    }

    @PostMapping("/comprobantes/{id}/enviar")
    @Operation(
        summary = "Enviar comprobante a SUNAT/OSE (Patrón Adapter)",
        description = "Adapta y envía el comprobante hacia el proveedor electrónico externo mediante OseAdapter."
    )
    public EnvioComprobante enviar(@PathVariable Long id) {
        return facturacion.enviar(id);
    }

    public record Monto(Long referenciaId, BigDecimal monto) {}

    @PostMapping("/comprobantes/{id}/pagos")
    @Operation(summary = "Registrar pago", description = "Registra un pago asociado a un comprobante.")
    public Pago pagar(@PathVariable Long id, @RequestBody Monto m) {
        return facturacion.pagar(id, m.referenciaId(), m.monto());
    }

    @PostMapping("/comprobantes/{id}/notas")
    @Operation(summary = "Emitir nota de crédito", description = "Genera una nota de crédito vinculada al comprobante.")
    public NotaCredito nota(@PathVariable Long id, @RequestBody Monto m) {
        return facturacion.acreditar(id, m.referenciaId(), m.monto());
    }

    @PostMapping("/reportes/resumen")
    @Operation(summary = "Generar resumen diario", description = "Consolida los comprobantes de una fecha específica.")
    public ResumenDiario resumen(@RequestParam Long empresaId, @RequestParam String fecha) {
        return reportes.resumen(empresaId, LocalDate.parse(fecha));
    }

    @PostMapping("/reportes/declaracion")
    @Operation(summary = "Generar declaración contable", description = "Calcula la declaración mensual de impuestos.")
    public DeclaracionContable declaracion(@RequestParam Long empresaId, @RequestParam String periodo) {
        return reportes.declaracion(empresaId, YearMonth.parse(periodo));
    }

    @PostMapping("/clientes")
    @Operation(summary = "Registrar cliente", description = "Crea un nuevo cliente receptor.")
    public ClienteReceptor cliente(@RequestBody ConsultaService.ClienteNuevo c) {
        return consultas.registrar(c);
    }

    @PostMapping("/productos")
    @Operation(summary = "Registrar producto", description = "Registra un nuevo producto o servicio.")
    public Producto producto(@RequestBody ConsultaService.ProductoNuevo p) {
        return consultas.registrarProducto(p);
    }

    @PutMapping("/productos/{id}")
    @Operation(summary = "Actualizar producto", description = "Actualiza los datos de un producto existente.")
    public Producto actualizarProducto(@PathVariable Long id, @RequestBody ConsultaService.ProductoNuevo p) {
        return consultas.actualizarProducto(id, p);
    }

    @PutMapping("/clientes/{id}")
    @Operation(summary = "Actualizar cliente", description = "Actualiza los datos de un cliente existente.")
    public ClienteReceptor actualizarCliente(@PathVariable Long id, @RequestBody ConsultaService.ClienteNuevo c) {
        return consultas.actualizarCliente(id, c);
    }

    public record Plan(int numero, LocalDate primerVencimiento) {}

    @PostMapping("/comprobantes/{id}/cuotas")
    @Operation(summary = "Programar cuotas", description = "Genera un cronograma de cuotas para pagos al crédito.")
    public List<CuotaPago> cuotas(@PathVariable Long id, @RequestBody Plan p) {
        return facturacion.programarCuotas(id, p.numero(), p.primerVencimiento());
    }

    @GetMapping("/comprobantes/{id}/cuotas")
    @Operation(summary = "Consultar cuotas", description = "Lista las cuotas programadas de un comprobante.")
    public List<CuotaPago> cuotas(@PathVariable Long id) {
        return facturacion.consultarCuotas(id);
    }

    @GetMapping("/comprobantes/{id}/respuesta")
    @Operation(summary = "Consultar respuesta SUNAT", description = "Obtiene el estado CDR devuelto por SUNAT/OSE.")
    public RespuestaSunat respuesta(@PathVariable Long id) {
        return facturacion.consultarRespuesta(id);
    }

    @ExceptionHandler({IllegalArgumentException.class, DateTimeParseException.class})
    public ResponseEntity<Map<String, String>> error(RuntimeException e) {
        return ResponseEntity.badRequest().body(Map.of("error", e.getMessage() == null ? "Solicitud inválida" : e.getMessage()));
    }
}
