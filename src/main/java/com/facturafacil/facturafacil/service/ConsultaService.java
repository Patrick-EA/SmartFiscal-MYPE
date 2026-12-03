package com.facturafacil.facturafacil.service;
import com.facturafacil.facturafacil.model.*;
import java.util.*;
public interface ConsultaService {
    record ClienteNuevo(Long empresaId,String tipoDocumento,String numeroDocumento,String razonSocial,String direccion,String email) {}
    record ProductoNuevo(Long empresaId, Long categoriaId, Long unidadId, String codigo, String descripcion, java.math.BigDecimal precioUnitario) {}
    Map<String,Object> catalogos();
    List<ComprobantePago> listar();
    List<DetalleImpuesto> detalles(Long id);
    ClienteReceptor registrar(ClienteNuevo cliente);
    Producto registrarProducto(ProductoNuevo producto);
    Producto actualizarProducto(Long id, ProductoNuevo producto);
    ClienteReceptor actualizarCliente(Long id, ClienteNuevo cliente);
}
