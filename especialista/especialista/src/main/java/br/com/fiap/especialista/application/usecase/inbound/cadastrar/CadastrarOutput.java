package br.com.fiap.especialista.application.usecase.inbound.cadastrar;

import br.com.fiap.especialista.application.domain.*;
import br.com.fiap.especialista.application.usecase.inbound.atualizar.AtualizarOutput;

import java.time.LocalDateTime;
import java.util.List;

public record CadastrarOutput(String idEspecialista, Servico tipo, String nome, String descricao, Status condicao, Especializacao especializacao, Address endereco, LocalDateTime inicioAtendimento, LocalDateTime fimAtendimento, List<LocalDateTime> listaAtendimento, long disponibilidade) {
    public static Especialista to (CadastrarOutput output){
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

    public static CadastrarOutput from (Especialista domain) {
        return new CadastrarOutput(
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

