package br.com.fiap.especialista.infra.addapter.inbound.mapper;

import br.com.fiap.especialista.application.domain.Especialista;
import br.com.fiap.especialista.infra.addapter.outbound.persistent.entity.EspecialistaEntity;

public interface IEspecialistaMapper {
    Especialista toDomain(EspecialistaEntity especialistaEntity);
    EspecialistaEntity toEntity(Especialista especialista);
}
