package edu.ups.pap.exa;

import java.util.Set;

public final class ConfiguracionRegistro {
    private static final ConfiguracionRegistro INSTANCIA=new ConfiguracionRegistro();

    

    public ConfiguracionRegistro() {
    }

    public static ConfiguracionRegistro obtenerInstancia() {
        return INSTANCIA;
    }

    public Set<String> dominiosPermitidos() {
        return Set.of("ups.edu.ec", "est.ups.edu.ec");
    }
}
