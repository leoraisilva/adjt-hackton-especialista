package br.com.fiap.especialista.application.usecase.inbound.localizar;

import br.com.fiap.especialista.application.domain.*;

public record LocalizarOutput (String idEspecialista, Servico tipo, String nome, String descricao, Status condicao, Especializacao especializacao, Address endereco) {
    public static Especialista to (LocalizarOutput output){
        return new Especialista.EspecialistaBuilder()
                .withIdEspecialista(output.idEspecialista())
                .withTipo(output.tipo())
                .withNome(output.nome())
                .withDescricao(output.descricao())
                .withCondicao(output.condicao())
                .withEspecializacao(output.especializacao())
                .withEndereco(output.endereco())
                .build();
    }

    public static LocalizarOutput from (Especialista domain) {
        return new LocalizarOutput(
                domain.getIdEspecialista(),
                domain.getTipo(),
                domain.getNome(),
                domain.getDescricao(),
                domain.getCondicao(),
                domain.getEspecializacao(),
                domain.getEndereco()
        );
    }
}
