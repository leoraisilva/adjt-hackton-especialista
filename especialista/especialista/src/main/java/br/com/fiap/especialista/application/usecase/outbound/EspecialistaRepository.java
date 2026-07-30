package br.com.fiap.especialista.application.usecase.outbound;

import br.com.fiap.especialista.application.domain.Address;
import br.com.fiap.especialista.application.domain.Especialista;

import java.util.List;

public interface EspecialistaRepository {
    Especialista cadastrar (Especialista especialista);
    Especialista buscar (String idEspecialista);
    Especialista atualizar (Especialista especialista);
    Especialista desativar (String idEspecialista);
    List<Especialista> listar ();
    List<Especialista> localizar (String cep);
    List<Especialista> examinar (String especializacao);
}
