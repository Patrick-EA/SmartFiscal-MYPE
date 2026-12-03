package com.facturafacil.facturafacil.pattern.strategy;
import java.math.*;
public final class IgvGeneral implements CalculoImpuesto {
    @Override public BigDecimal calcular(BigDecimal subtotal) { return subtotal.multiply(new BigDecimal("0.18")).setScale(2, RoundingMode.HALF_UP); }
}
