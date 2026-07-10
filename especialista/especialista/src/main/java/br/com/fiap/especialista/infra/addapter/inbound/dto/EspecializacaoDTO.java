package br.com.fiap.especialista.infra.addapter.inbound.dto;

import br.com.fiap.especialista.application.domain.Especializacao;
import br.com.fiap.especialista.application.domain.Tipo;

public record EspecializacaoDTO(String idEspecializacao, String tipo, String area) {
    public static Especializacao to (EspecializacaoDTO dto) {
        return new Especializacao.EspecializacaoBuilder()
                .withIdEspecializacao(dto.idEspecializacao())
                .withTipo(Tipo.valueOf(dto.tipo()))
                .withArea(dto.area())
                .build();
    }
}
