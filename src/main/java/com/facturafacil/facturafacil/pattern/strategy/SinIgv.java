package com.facturafacil.facturafacil.pattern.strategy;
import java.math.BigDecimal;
public final class SinIgv implements CalculoImpuesto {
    @Override public BigDecimal calcular(BigDecimal subtotal) { return BigDecimal.ZERO.setScale(2); }
}
