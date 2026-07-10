package br.com.fiap.especialista.application.usecase.inbound.cadastrar;

import br.com.fiap.especialista.application.domain.*;
import br.com.fiap.especialista.application.usecase.inbound.atualizar.AtualizarOutput;

public record CadastrarInput (Servico tipo, String nome, String descricao, Status condicao, Especializacao especializacao, Address endereco) {
    public static CadastrarInput from (Especialista domain) {
        return new CadastrarInput(
                domain.getTipo(),
                domain.getNome(),
                domain.getDescricao(),
                domain.getCondicao(),
                domain.getEspecializacao(),
                domain.getEndereco()
        );
    }

    public static Especialista to (CadastrarInput input){
        return new Especialista.EspecialistaBuilder()
                .withIdEspecialista(null)
                .withTipo(input.tipo())
                .withNome(input.nome())
                .withDescricao(input.descricao())
                .withCondicao(input.condicao())
                .withEspecializacao(input.especializacao())
                .withEndereco(input.endereco())
                .build();
    }
}
