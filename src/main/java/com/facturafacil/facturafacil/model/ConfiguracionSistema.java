package com.facturafacil.facturafacil.model;

/** Configuración común, una instancia por proceso Java. */
public final class ConfiguracionSistema {
    private static ConfiguracionSistema instancia;
    private final String nombreSistema = "SmartFiscal MYPE";
    private final String version = "1.0.0";
    private final String ambiente = "DESARROLLO";
    private final String urlOseSunat = "NO_CONFIGURADA";
    private ConfiguracionSistema() { }
    public static synchronized ConfiguracionSistema getInstance() {
        if (instancia == null) { instancia = new ConfiguracionSistema(); }
        return instancia;
    }
    public String getNombreSistema() { return nombreSistema; }
    public String getVersion() { return version; }
    public String getAmbiente() { return ambiente; }
    public String getUrlOseSunat() { return urlOseSunat; }
}
