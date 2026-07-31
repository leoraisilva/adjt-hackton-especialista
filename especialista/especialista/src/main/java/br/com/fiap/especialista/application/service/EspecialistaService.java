package br.com.fiap.especialista.application.service;

import br.com.fiap.especialista.application.usecase.inbound.EspecialistaPort;
import br.com.fiap.especialista.application.usecase.inbound.atualizar.AtualizarInput;
import br.com.fiap.especialista.application.usecase.inbound.atualizar.AtualizarOutput;
import br.com.fiap.especialista.application.usecase.inbound.buscar.BuscarOutput;
import br.com.fiap.especialista.application.usecase.inbound.cadastrar.CadastrarInput;
import br.com.fiap.especialista.application.usecase.inbound.cadastrar.CadastrarOutput;
import br.com.fiap.especialista.application.usecase.inbound.desativar.DesativarOutput;
import br.com.fiap.especialista.application.usecase.inbound.examinar.ExaminarOutput;
import br.com.fiap.especialista.application.usecase.inbound.listar.ListarOutput;
import br.com.fiap.especialista.application.usecase.inbound.localizar.LocalizarOutput;
import br.com.fiap.especialista.application.usecase.outbound.EspecialistaRepository;

import java.util.List;

public class EspecialistaService implements EspecialistaPort {

    private final EspecialistaRepository repository;
    public EspecialistaService(EspecialistaRepository repository) {
        this.repository = repository;
    }

    @Override
    public CadastrarOutput cadastrar(CadastrarInput input) {
        return CadastrarOutput.from(repository.cadastrar(CadastrarInput.to(input)));
    }

    @Override
    public BuscarOutput buscar(String especialista) {
        return BuscarOutput.from(repository.buscar(especialista));
    }

    @Override
    public AtualizarOutput atualizar(AtualizarInput input) {
        return AtualizarOutput.from(repository.atualizar(AtualizarInput.to(input)));
    }

    @Override
    public DesativarOutput desativar(String especialista) {
        return DesativarOutput.from(repository.desativar(especialista));
    }

    @Override
    public List<ListarOutput> listar() {
        return repository.listar().stream()
                .map(ListarOutput::from)
                .toList();
    }

    @Override
    public List<LocalizarOutput> localizar(String cep) {
        return repository.localizar(cep).stream()
                .map(LocalizarOutput::from)
                .toList();
    }

    @Override
    public List<ExaminarOutput> examinar(String especializacao) {
        return repository.examinar(especializacao).stream()
                .map(ExaminarOutput::from)
                .toList();
    }
}
