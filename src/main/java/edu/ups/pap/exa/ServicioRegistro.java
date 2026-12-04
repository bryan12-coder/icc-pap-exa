package edu.ups.pap.exa;

import java.util.ArrayList;
import java.util.List;

public final class ServicioRegistro implements Registro {
    private final Registro registro;
    private final List<OyenteRegistro> oyentes= new ArrayList<>();
    public ServicioRegistro(Registro registro) {
        this.registro=registro;
    }

    public void suscribir(OyenteRegistro oyente) {
        if(!oyentes.contains(oyente)){
            oyentes.add(oyente);
        }
    }

    public void desuscribir(OyenteRegistro oyente) {
        oyentes.remove(oyente);
    }

    @Override
    public boolean registrar(Solicitud solicitud) {
        boolean resultado=registro.registrar(solicitud);
        if(resultado){
            for(OyenteRegistro oyente:List.copyOf(oyentes)){
                oyente.alAceptar(solicitud);
            }
        }
        return resultado;
    }
}
