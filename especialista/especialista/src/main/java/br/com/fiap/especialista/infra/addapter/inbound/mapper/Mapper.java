package br.com.fiap.especialista.infra.addapter.inbound.mapper;

import br.com.fiap.especialista.application.domain.*;
import br.com.fiap.especialista.infra.addapter.outbound.persistent.entity.AddressEntity;
import br.com.fiap.especialista.infra.addapter.outbound.persistent.entity.EspecialistaEntity;
import br.com.fiap.especialista.infra.addapter.outbound.persistent.entity.EspecializacaoEntity;

public class Mapper implements IEspecializacaoMapper, IAddressMapper, IEspecialistaMapper {
    private final EspecialistaFactory especialistaFactory;
    private final AddressFactory addressFactory;
    private final EspecializacaoFactory especializacaoFactory;

    public Mapper(EspecialistaFactory especialistaFactory, AddressFactory addressFactory, EspecializacaoFactory especializacaoFactory) {
        this.especialistaFactory = especialistaFactory;
        this.addressFactory = addressFactory;
        this.especializacaoFactory = especializacaoFactory;
    }

    @Override
    public AddressEntity toEntity(Address address) {
        return new AddressEntity(
                address.getCep(),
                address.getCodigoMunicipio(),
                address.getLogradouro(),
                address.getComplemento(),
                address.getBairro(),
                address.getLocalidade(),
                address.getEstado(),
                address.getUF()
        );
    }

    @Override
    public Address toDomain(AddressEntity addressEntity) {
        return addressFactory.novoAddress(
                addressEntity.getCep(),
                addressEntity.getCodigoMunicipio(),
                addressEntity.getLogradouro(),
                addressEntity.getComplemento(),
                addressEntity.getBairro(),
                addressEntity.getLocalidade(),
                addressEntity.getEstado(),
                addressEntity.getUf()
        );
    }

    @Override
    public Especialista toDomain(EspecialistaEntity especialistaEntity) {
        return especialistaFactory.novoEspecialista(
                especialistaEntity.getIdEspecialista(),
                Servico.valueOf(especialistaEntity.getTipo()),
                especialistaEntity.getNome(),
                especialistaEntity.getDescricao(),
                Status.valueOf(especialistaEntity.getCondicao()),
                toDomain(especialistaEntity.getEspecializacao()),
                toDomain(especialistaEntity.getEndereco()),
                especialistaEntity.getInicioAtendimento(),
                especialistaEntity.getFimAtendimento(),
                especialistaEntity.getListaAtendimento(),
                especialistaEntity.getDisponibilidade()
        );
    }

    @Override
    public EspecialistaEntity toEntity(Especialista especialista) {
        return new EspecialistaEntity(
                especialista.getIdEspecialista(),
                especialista.getTipo().name(),
                especialista.getNome(),
                especialista.getDescricao(),
                especialista.getCondicao().name(),
                toEntity(especialista.getEspecializacao()),
                toEntity(especialista.getEndereco()),
                especialista.getInicioAtendimento(),
                especialista.getInicioAtendimento(),
                especialista.getListaAtendimento(),
                especialista.getDisponibilidade()
        );
    }

    @Override
    public EspecializacaoEntity toEntity(Especializacao especializacao) {
        return new EspecializacaoEntity(
                especializacao.getIdEspecializacao(),
                especializacao.getTipo().name(),
                especializacao.getArea()
        );
    }

    @Override
    public Especializacao toDomain(EspecializacaoEntity especializacaoEntity) {
        return especializacaoFactory.novoEspecializacao(
                especializacaoEntity.getIdEspecializacao(),
                Tipo.valueOf(especializacaoEntity.getTipo()),
                especializacaoEntity.getArea()
        );
    }
}
