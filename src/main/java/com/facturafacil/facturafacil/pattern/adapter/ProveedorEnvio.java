package com.facturafacil.facturafacil.pattern.adapter;
import com.facturafacil.facturafacil.model.*;
/** Contrato interno de envío. No implica una conexión real a SUNAT. */
public interface ProveedorEnvio { String enviar(ComprobantePago comprobante); }
