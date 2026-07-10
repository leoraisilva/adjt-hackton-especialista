package br.com.fiap.especialista.infra.addapter.inbound.mapper;

import br.com.fiap.especialista.application.domain.Address;
import br.com.fiap.especialista.infra.addapter.outbound.persistent.entity.AddressEntity;

public interface IAddressMapper {
    AddressEntity toEntity(Address address);
    Address toDomain(AddressEntity addressEntity);
}
