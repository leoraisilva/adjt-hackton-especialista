package br.com.fiap.especialista.application.usecase.inbound.listar;

import br.com.fiap.especialista.application.usecase.inbound.EspecialistaPort;

import java.util.List;

public class Listar {
    private final EspecialistaPort port;

    public Listar(EspecialistaPort port) {
        this.port = port;
    }

    public List<ListarOutput> listar () {
        return port.listar();
    }
}
