package com.facturafacil.facturafacil;
import com.facturafacil.facturafacil.model.*;
import java.math.*;
import com.facturafacil.facturafacil.pattern.factory.*;
import com.facturafacil.facturafacil.pattern.strategy.*;
import com.facturafacil.facturafacil.pattern.adapter.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class PatronesTest {
    @Test void singletonComparteInstancia() { assertSame(ConfiguracionSistema.getInstance(),ConfiguracionSistema.getInstance()); }
    @Test void estrategiasCalculanImpuesto() { assertEquals(new BigDecimal("4.50"),new IgvGeneral().calcular(new BigDecimal("25"))); assertEquals(new BigDecimal("0.00"),new SinIgv().calcular(new BigDecimal("25"))); }
    @Test void factoryCreaBoleta() { var e=new EmpresaEmisora(); var serie=new SerieComprobante(e,new Sucursal(),"B001","BOLETA",1); var c=new BoletaFactory().crear(e,new ClienteReceptor(),serie,new Moneda()); assertEquals("BOLETA",c.getTipoComprobante()); assertEquals(1,c.getNumero()); }
    @Test void factoryRechazaSerieIncompatible() { var e=new EmpresaEmisora(); var serie=new SerieComprobante(e,new Sucursal(),"B001","BOLETA",1); assertThrows(IllegalArgumentException.class,()->new FacturaFactory().crear(e,new ClienteReceptor(),serie,new Moneda())); }
    @Test void adapterDevuelveTicketSimulado() { var e=new EmpresaEmisora(); e.setRuc("20000000001"); var c=new ComprobantePago(); c.setEmpresaEmisora(e); c.setSerie("B001"); c.setNumero(1); assertEquals("SIM-20000000001-B001-1",new OseAdapter().enviar(c)); }
}
