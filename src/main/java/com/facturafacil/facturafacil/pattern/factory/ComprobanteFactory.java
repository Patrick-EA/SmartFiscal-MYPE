package com.facturafacil.facturafacil.pattern.factory;
import com.facturafacil.facturafacil.model.*;
/** Factory Method: cada creador concreto construye su comprobante. */
public abstract class ComprobanteFactory {
    public final ComprobantePago crear(EmpresaEmisora empresa, ClienteReceptor cliente, SerieComprobante serie, Moneda moneda) {
        if (!tipo().equals(serie.getTipoComprobante())) throw new IllegalArgumentException("Serie incompatible");
        return construir(empresa,cliente,serie,moneda);
    }
    protected abstract String tipo();
    protected abstract ComprobantePago construir(EmpresaEmisora empresa, ClienteReceptor cliente, SerieComprobante serie, Moneda moneda);
}
