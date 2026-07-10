package br.com.fiap.especialista.application.usecase.inbound.buscar;

import br.com.fiap.especialista.application.usecase.inbound.EspecialistaPort;

public class Buscar {
    private final EspecialistaPort port;

    public Buscar(EspecialistaPort port) {
        this.port = port;
    }

    public BuscarOutput buscar (String input) {
        return port.buscar(input);
    }
}
