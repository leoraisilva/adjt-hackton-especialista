package br.com.fiap.especialista.application.usecase.inbound.examinar;

import br.com.fiap.especialista.application.domain.*;
import br.com.fiap.especialista.application.usecase.inbound.listar.ListarOutput;

import java.time.LocalDateTime;
import java.util.List;

public record ExaminarOutput(String idEspecialista, Servico tipo, String nome, String descricao, Status condicao, Especializacao especializacao, Address endereco, LocalDateTime inicioAtendimento, LocalDateTime fimAtendimento, List<LocalDateTime> listaAtendimento, long disponibilidade) {
    public static Especialista to (ExaminarOutput output){
        return new Especialista.EspecialistaBuilder()
                .withIdEspecialista(output.idEspecialista())
                .withTipo(output.tipo())
                .withNome(output.nome())
                .withDescricao(output.descricao())
                .withCondicao(output.condicao())
                .withEspecializacao(output.especializacao())
                .withEndereco(output.endereco())
                .withInicioAtendimento(output.inicioAtendimento())
                .withFimAtendimento(output.fimAtendimento())
                .withListaAtendimento(output.listaAtendimento())
                .withDisponibilidade(output.disponibilidade())
                .build();
    }

    public static ExaminarOutput from (Especialista domain) {
        return new ExaminarOutput(
                domain.getIdEspecialista(),
                domain.getTipo(),
                domain.getNome(),
                domain.getDescricao(),
                domain.getCondicao(),
                domain.getEspecializacao(),
                domain.getEndereco(),
                domain.getInicioAtendimento(),
                domain.getFimAtendimento(),
                domain.getListaAtendimento(),
                domain.getDisponibilidade()
        );
    }
}
