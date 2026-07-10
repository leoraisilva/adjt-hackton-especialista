package br.com.fiap.especialista.application.usecase.inbound.localizar;

import br.com.fiap.especialista.application.usecase.inbound.EspecialistaPort;

import java.util.List;

public class Localizar {
    private final EspecialistaPort port;

    public Localizar(EspecialistaPort port) {
        this.port = port;
    }

    public List<LocalizarOutput> localizar (String input) {
        return port.localizar(input);
    }
}
