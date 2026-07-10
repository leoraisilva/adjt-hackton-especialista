package br.com.fiap.especialista.application.usecase.inbound.desativar;

import br.com.fiap.especialista.application.usecase.inbound.EspecialistaPort;

public class Desativar {
    private final EspecialistaPort port;

    public Desativar(EspecialistaPort port) {
        this.port = port;
    }

    public DesativarOutput desativar (String input) {
        return port.desativar(input);
    }
}
