package br.com.fiap.especialista.application.usecase.inbound.examinar;

import br.com.fiap.especialista.application.usecase.inbound.EspecialistaPort;

import java.util.List;

public class Examinar {
    private final EspecialistaPort especialistaPort;

    public Examinar (EspecialistaPort especialistaPort) {
        this.especialistaPort = especialistaPort;
    }

    public List<ExaminarOutput> examinar (String especializacao) {
        return especialistaPort.examinar(especializacao);
    }
}
