package com.facturafacil.facturafacil.service;
import com.facturafacil.facturafacil.model.*;
import java.math.*;
import java.time.*;
import java.util.*;
public interface FacturacionService {
    record Linea(Long productoId, BigDecimal cantidad, boolean sinIgv) { }
    record Emision(Long clienteId, Long serieId, Long monedaId, List<Linea> lineas) { }
    ComprobantePago emitir(Emision solicitud);
    EnvioComprobante enviar(Long id);
    Pago pagar(Long id, Long metodoId, BigDecimal monto);
    NotaCredito acreditar(Long id, Long motivoId, BigDecimal monto);
    List<CuotaPago> programarCuotas(Long id, int numero, LocalDate primerVencimiento);
    List<CuotaPago> consultarCuotas(Long id);
    RespuestaSunat consultarRespuesta(Long id);
}
