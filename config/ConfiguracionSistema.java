package config;

public class ConfiguracionSistema {
    private static ConfiguracionSistema instancia;
    private double impuesto = 0.19;
    private String moneda = "COP";

    private ConfiguracionSistema() {}

    public static ConfiguracionSistema getInstancia() {
        if (instancia == null) {
            instancia = new ConfiguracionSistema();
        }
        return instancia;
    }

    public double getImpuesto() {
        return impuesto;
    }

    public String getMoneda() {
        return moneda;
    }
}
