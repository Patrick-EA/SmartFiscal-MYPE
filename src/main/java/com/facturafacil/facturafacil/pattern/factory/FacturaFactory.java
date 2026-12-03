package com.facturafacil.facturafacil.pattern.factory;
import com.facturafacil.facturafacil.model.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
public final class FacturaFactory extends ComprobanteFactory {
    @Override protected String tipo() { return "FACTURA"; }
    @Override protected ComprobantePago construir(EmpresaEmisora empresa, ClienteReceptor cliente, SerieComprobante serie, Moneda moneda) {
        return new ComprobantePago(empresa, cliente, serie, moneda, serie.getSucursal(), serie.getSerie(), serie.getUltimoNumero(), LocalDateTime.now(), tipo(), "PENDIENTE", BigDecimal.ZERO);
    }
}
