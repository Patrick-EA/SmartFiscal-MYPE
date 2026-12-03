package com.facturafacil.facturafacil.pattern.adapter;
import com.facturafacil.facturafacil.model.*;
import org.springframework.stereotype.Component;
@Component
public class OseAdapter implements ProveedorEnvio {
    private final OseSimulado ose = new OseSimulado();
    @Override public String enviar(ComprobantePago c) { return ose.procesar(c.getEmpresaEmisora().getRuc() + "-" + c.getSerie() + "-" + c.getNumero()); }
}
