package com.facturafacil.facturafacil.service.impl;
import com.facturafacil.facturafacil.model.*;
import com.facturafacil.facturafacil.repository.*;
import java.math.*;
import java.time.*;
import com.facturafacil.facturafacil.service.ReporteService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
@Service
public class ReporteServiceImpl implements ReporteService {
    private final EmpresaEmisoraRepository empresas; private final ComprobantePagoRepository comprobantes;
    private final DetalleImpuestoRepository detalles; private final ResumenDiarioRepository resumenes; private final DeclaracionContableRepository declaraciones;
    public ReporteServiceImpl(EmpresaEmisoraRepository empresas,ComprobantePagoRepository comprobantes,DetalleImpuestoRepository detalles,ResumenDiarioRepository resumenes,DeclaracionContableRepository declaraciones){this.empresas=empresas;this.comprobantes=comprobantes;this.detalles=detalles;this.resumenes=resumenes;this.declaraciones=declaraciones;}
    /** Consolidado bruto de boletas; no es un envío tributario. */
    @Override @Transactional public ResumenDiario resumen(Long empresaId,LocalDate fecha){
        EmpresaEmisora e=empresas.findById(empresaId).orElseThrow(()->new IllegalArgumentException("Empresa inexistente"));
        var lista=comprobantes.findByEmpresaEmisoraId(empresaId).stream().filter(c->c.getFechaEmision().toLocalDate().equals(fecha)&&"BOLETA".equals(c.getTipoComprobante())).toList();
        var total=lista.stream().map(ComprobantePago::getTotal).reduce(BigDecimal.ZERO,BigDecimal::add);
        return resumenes.save(new ResumenDiario(e,fecha,"NO_ENVIADO","INTERNO",lista.size(),total));
    }
    /** IGV bruto registrado, sin ajustes fiscales ni notas de crédito. */
    @Override @Transactional public DeclaracionContable declaracion(Long empresaId,YearMonth periodo){
        EmpresaEmisora e=empresas.findById(empresaId).orElseThrow(()->new IllegalArgumentException("Empresa inexistente"));
        BigDecimal igv=comprobantes.findByEmpresaEmisoraId(empresaId).stream().filter(c->YearMonth.from(c.getFechaEmision()).equals(periodo)).flatMap(c->detalles.findByComprobantePagoId(c.getId()).stream()).map(DetalleImpuesto::getIgv).reduce(BigDecimal.ZERO,BigDecimal::add);
        return declaraciones.save(new DeclaracionContable(e,periodo.toString(),igv,"INTERNO"));
    }
}
