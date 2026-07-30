package br.com.fiap.especialista.application.usecase.inbound;

import br.com.fiap.especialista.application.usecase.inbound.atualizar.AtualizarInput;
import br.com.fiap.especialista.application.usecase.inbound.atualizar.AtualizarOutput;
import br.com.fiap.especialista.application.usecase.inbound.buscar.BuscarOutput;
import br.com.fiap.especialista.application.usecase.inbound.cadastrar.CadastrarInput;
import br.com.fiap.especialista.application.usecase.inbound.cadastrar.CadastrarOutput;
import br.com.fiap.especialista.application.usecase.inbound.desativar.DesativarOutput;
import br.com.fiap.especialista.application.usecase.inbound.examinar.ExaminarOutput;
import br.com.fiap.especialista.application.usecase.inbound.listar.ListarOutput;
import br.com.fiap.especialista.application.usecase.inbound.localizar.LocalizarOutput;

import java.util.List;

public interface EspecialistaPort {
    CadastrarOutput cadastrar (CadastrarInput input);
    BuscarOutput buscar (String especialista);
    AtualizarOutput atualizar (AtualizarInput input);
    DesativarOutput desativar (String especialista);
    List<ListarOutput> listar ();
    List<LocalizarOutput> localizar (String cep);
    List<ExaminarOutput> examinar (String especializacao);
}
