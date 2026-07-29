package br.com.fiap.especialista.infra.addapter.inbound.dto;

import br.com.fiap.especialista.application.domain.Especialista;
import br.com.fiap.especialista.application.domain.Servico;
import br.com.fiap.especialista.application.domain.Status;

import java.time.LocalDateTime;

public record EspecialistaDTO (String idEspecialista, String tipo, String nome, String descricao, String condicao, EspecializacaoDTO especializacao, AddressDTO endereco, LocalDateTime inicioAtendimento, LocalDateTime fimAtendimento, long disponibilidade) {
    public static Especialista to(EspecialistaDTO dto) {
        return new Especialista.EspecialistaBuilder()
                .withIdEspecialista(dto.idEspecialista())
                .withNome(dto.nome())
                .withTipo(Servico.valueOf(dto.tipo()))
                .withDescricao(dto.descricao())
                .withCondicao(Status.valueOf(dto.condicao()))
                .withEspecializacao(EspecializacaoDTO.to(dto.especializacao()))
                .withEndereco(AddressDTO.to(dto.endereco()))
                .withInicioAtendimento(dto.inicioAtendimento())
                .withFimAtendimento(dto.fimAtendimento())
                .withDisponibilidade(dto.disponibilidade())
                .build();
    }
}
