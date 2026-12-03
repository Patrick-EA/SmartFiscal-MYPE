package com.facturafacil.facturafacil.config;
import com.facturafacil.facturafacil.model.*;
import com.facturafacil.facturafacil.repository.*;
import java.math.*;
import java.time.*;
import org.springframework.context.annotation.*;
import org.springframework.boot.CommandLineRunner;
@Configuration
public class DatosDemo {
    @Bean CommandLineRunner iniciar(EmpresaEmisoraRepository empresas,ClienteReceptorRepository clientes,CategoriaProductoRepository categorias,UnidadMedidaRepository unidades,ProductoRepository productos,SucursalRepository sucursales,SerieComprobanteRepository series,MonedaRepository monedas,RolRepository roles,UsuarioRepository usuarios,MetodoPagoRepository metodos,MotivoNotaCreditoRepository motivos,EventoBitacoraRepository eventos, TipoDocumentoRepository documentos, TipoImpuestoRepository impuestos, PermisoRepository permisos){
        return args->{
            if(empresas.count()>0) return;
            var dni=documentos.save(new TipoDocumento("DNI","Documento nacional de identidad"));
            var ruc=documentos.save(new TipoDocumento("RUC","Registro único de contribuyentes"));
            impuestos.save(new TipoImpuesto("IGV_GENERAL",new BigDecimal("0.18")));
            impuestos.save(new TipoImpuesto("SIN_IGV",BigDecimal.ZERO));
            var e=empresas.save(new EmpresaEmisora("20000000001","Ferretería Demo","Dirección de prueba","NO_VERIFICADO"));
            clientes.save(new ClienteReceptor(e,dni,"00000001","Cliente demo","Dirección demo","cliente@example.test"));
            clientes.save(new ClienteReceptor(e,ruc,"20000000002","Empresa cliente demo","Dirección demo","empresa@example.test"));
            var cat=categorias.save(new CategoriaProducto(e,"Herramientas")); var unidad=unidades.save(new UnidadMedida("NIU","Unidad"));
            productos.save(new Producto(e,cat,unidad,"P001","Martillo",new BigDecimal("25.00")));
            productos.save(new Producto(e,cat,unidad,"P002","Destornillador",new BigDecimal("10.00")));
            var suc=sucursales.save(new Sucursal(e,"Principal","Dirección demo"));
            series.save(new SerieComprobante(e,suc,"B001","BOLETA",0)); series.save(new SerieComprobante(e,suc,"F001","FACTURA",0));
            monedas.save(new Moneda("PEN","Sol")); var rol=new Rol("OPERADOR","Rol de demostración sin autenticación");
            rol.getPermisos().add(permisos.save(new Permiso("EMITIR","Registrar comprobantes")));
            rol.getPermisos().add(permisos.save(new Permiso("CONSULTAR","Consultar operaciones")));
            rol=roles.save(rol);
            var u=usuarios.save(new Usuario(e,rol,"Operador demo","operador@example.test"));
            metodos.save(new MetodoPago("EFECTIVO")); metodos.save(new MetodoPago("TRANSFERENCIA")); motivos.save(new MotivoNotaCredito("01","Ajuste interno"));
            eventos.save(new EventoBitacora(e,u,"INICIO_DEMO",LocalDateTime.now()));
            System.out.println(ConfiguracionSistema.getInstance().getNombreSistema()+" - entorno simulado");
        };
    }
}
