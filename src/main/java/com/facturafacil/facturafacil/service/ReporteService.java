package com.facturafacil.facturafacil.service;
import com.facturafacil.facturafacil.model.*;
import java.time.*;
public interface ReporteService {
    ResumenDiario resumen(Long empresaId, LocalDate fecha);
    DeclaracionContable declaracion(Long empresaId, YearMonth periodo);
}
