package br.com.fiap.especialista.infra.addapter.inbound.dto;

import br.com.fiap.especialista.application.domain.Especialista;
import br.com.fiap.especialista.application.domain.Servico;
import br.com.fiap.especialista.application.domain.Status;

public record EspecialistaNovoDTO (String tipo, String nome, String descricao, String condicao, EspecializacaoDTO especializacao, AddressDTO endereco) {
    public static Especialista to (EspecialistaNovoDTO especialistaDTO) {
        return new Especialista.EspecialistaBuilder()
                .withNome(especialistaDTO.nome())
                .withDescricao(especialistaDTO.descricao())
                .withCondicao(Status.valueOf(especialistaDTO.condicao()))
                .withTipo(Servico.valueOf(especialistaDTO.tipo()))
                .withEspecializacao(EspecializacaoDTO.to(especialistaDTO.especializacao()))
                .withEndereco(AddressDTO.to(especialistaDTO.endereco()))
                .build();
    }

}
