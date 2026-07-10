package br.com.fiap.especialista.application.usecase.inbound.atualizar;

import br.com.fiap.especialista.application.usecase.inbound.EspecialistaPort;

public class Atualizar {
    private final EspecialistaPort port;

    public Atualizar(EspecialistaPort port) {
        this.port = port;
    }

    public AtualizarOutput atualizar (AtualizarInput input) {
        return port.atualizar(input);
    }
}
