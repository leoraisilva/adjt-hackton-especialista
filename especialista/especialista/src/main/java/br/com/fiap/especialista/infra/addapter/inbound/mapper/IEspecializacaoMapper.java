package br.com.fiap.especialista.infra.addapter.inbound.mapper;

import br.com.fiap.especialista.application.domain.Especializacao;
import br.com.fiap.especialista.infra.addapter.outbound.persistent.entity.EspecializacaoEntity;

public interface IEspecializacaoMapper {
    EspecializacaoEntity toEntity(Especializacao especializacao);
    Especializacao toDomain(EspecializacaoEntity especializacaoEntity);
}
