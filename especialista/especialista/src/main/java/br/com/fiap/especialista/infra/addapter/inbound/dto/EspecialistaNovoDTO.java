package br.com.fiap.especialista.infra.addapter.inbound.dto;

import br.com.fiap.especialista.application.domain.Especialista;
import br.com.fiap.especialista.application.domain.Servico;
import br.com.fiap.especialista.application.domain.Status;

import java.time.LocalDateTime;
import java.util.List;

public record EspecialistaNovoDTO (String tipo, String nome, String descricao, String condicao, EspecializacaoDTO especializacao, AddressDTO endereco, LocalDateTime inicioAtendimento, LocalDateTime fimAtendimento, List<LocalDateTime> listaAtendimento, long disponibilidade) {
    public static Especialista to (EspecialistaNovoDTO especialistaDTO) {
        return new Especialista.EspecialistaBuilder()
                .withNome(especialistaDTO.nome())
                .withDescricao(especialistaDTO.descricao())
                .withCondicao(Status.valueOf(especialistaDTO.condicao()))
                .withTipo(Servico.valueOf(especialistaDTO.tipo()))
                .withEspecializacao(EspecializacaoDTO.to(especialistaDTO.especializacao()))
                .withEndereco(AddressDTO.to(especialistaDTO.endereco()))
                .withInicioAtendimento(especialistaDTO.inicioAtendimento())
                .withFimAtendimento(especialistaDTO.fimAtendimento())
                .withListaAtendimento(especialistaDTO.listaAtendimento())
                .withDisponibilidade(especialistaDTO.disponibilidade())
                .build();
    }

}
