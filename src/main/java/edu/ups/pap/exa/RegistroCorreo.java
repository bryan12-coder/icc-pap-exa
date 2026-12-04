package edu.ups.pap.exa;

import java.util.regex.Pattern;

public final class RegistroCorreo implements Registro {
     private final Registro siguiente;
     private static final Pattern REGEX=Pattern.compile("[A-Za-z0-9](?:[A-Za-z0-9._-]*[A-Za-z0-9])?@" + "(?:ups\\.edu\\.ec|est\\.ups\\\\.edu\\.ec)", Pattern.CASE_INSENSITIVE);

    public RegistroCorreo(Registro siguiente) {
        this.siguiente=siguiente;
    }

    /**
     * (non-Javadoc)
     * Validar que la solicitud y el correo de esta no sean nulos
     * Validar que cumpla con la expresion regular
     * Validar que se registre siguiente.registrar(solicitud)
     * 
     * @see edu.ups.pap.exa.Registro#registrar(edu.ups.pap.exa.Solicitud)
     */
    @Override
    public boolean registrar(Solicitud solicitud) {
        if(solicitud==null|| solicitud.correo()==null){
            return false;

        }
        String correo=solicitud.correo();
        if(!REGEX.matcher(correo).matches()){
            return false;
        }
        String dominio=correo.substring(correo.indexOf('@') + 1).toLowerCase(java.util.Locale.ROOT);
        if(!ConfiguracionRegistro.obtenerInstancia().dominiosPermitidos().contains(dominio)){
            return false;
        }
         return siguiente.registrar(solicitud);
    }
}
