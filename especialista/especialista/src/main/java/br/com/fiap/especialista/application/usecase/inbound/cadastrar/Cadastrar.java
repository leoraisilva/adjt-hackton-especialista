package br.com.fiap.especialista.application.usecase.inbound.cadastrar;

import br.com.fiap.especialista.application.usecase.inbound.EspecialistaPort;

public class Cadastrar {
    private final EspecialistaPort port;

    public Cadastrar(EspecialistaPort port) {
        this.port = port;
    }

    public CadastrarOutput cadastrar (CadastrarInput input) {
        return port.cadastrar(input);
    }
}
