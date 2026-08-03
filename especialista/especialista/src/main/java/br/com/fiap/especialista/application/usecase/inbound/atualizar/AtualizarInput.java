package br.com.fiap.especialista.application.usecase.inbound.atualizar;

import br.com.fiap.especialista.application.domain.*;
import br.com.fiap.especialista.application.usecase.inbound.cadastrar.CadastrarInput;

import java.time.LocalDateTime;
import java.util.List;

public record AtualizarInput(String idEspecialista, Servico tipo, String nome, String descricao, Status condicao, Especializacao especializacao, Address endereco, LocalDateTime inicioAtendimento, LocalDateTime fimAtendimento, List<LocalDateTime> listaAtendimento, long disponibilidade) {
    public static  AtualizarInput from (Especialista domain) {
        return new AtualizarInput(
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

    public static Especialista to (AtualizarInput input){
        return new Especialista.EspecialistaBuilder()
                .withIdEspecialista(input.idEspecialista())
                .withTipo(input.tipo())
                .withNome(input.nome())
                .withDescricao(input.descricao())
                .withCondicao(input.condicao())
                .withEspecializacao(input.especializacao())
                .withEndereco(input.endereco())
                .withInicioAtendimento(input.inicioAtendimento())
                .withFimAtendimento(input.fimAtendimento())
                .withListaAtendimento(input.listaAtendimento())
                .withDisponibilidade(input.disponibilidade())
                .build();
    }
}
