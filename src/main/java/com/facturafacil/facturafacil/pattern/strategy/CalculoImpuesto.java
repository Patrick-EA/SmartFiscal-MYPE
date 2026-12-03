package com.facturafacil.facturafacil.pattern.strategy;
import java.math.BigDecimal;
/** Contrato para calcular impuestos sin acoplar la emisión a una tasa. */
public interface CalculoImpuesto { BigDecimal calcular(BigDecimal subtotal); }
