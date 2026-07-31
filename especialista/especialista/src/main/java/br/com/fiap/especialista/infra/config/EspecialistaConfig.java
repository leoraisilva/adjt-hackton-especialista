package br.com.fiap.especialista.infra.config;

import br.com.fiap.especialista.application.domain.*;
import br.com.fiap.especialista.application.service.EspecialistaService;
import br.com.fiap.especialista.application.usecase.inbound.EspecialistaPort;
import br.com.fiap.especialista.application.usecase.inbound.atualizar.Atualizar;
import br.com.fiap.especialista.application.usecase.inbound.buscar.Buscar;
import br.com.fiap.especialista.application.usecase.inbound.cadastrar.Cadastrar;
import br.com.fiap.especialista.application.usecase.inbound.desativar.Desativar;
import br.com.fiap.especialista.application.usecase.inbound.examinar.Examinar;
import br.com.fiap.especialista.application.usecase.inbound.listar.Listar;
import br.com.fiap.especialista.application.usecase.inbound.localizar.Localizar;
import br.com.fiap.especialista.application.usecase.outbound.EspecialistaRepository;
import br.com.fiap.especialista.infra.addapter.gateway.EspecialistaImplRepository;
import br.com.fiap.especialista.infra.addapter.inbound.mapper.IAddressMapper;
import br.com.fiap.especialista.infra.addapter.inbound.mapper.IEspecialistaMapper;
import br.com.fiap.especialista.infra.addapter.inbound.mapper.IEspecializacaoMapper;
import br.com.fiap.especialista.infra.addapter.inbound.mapper.Mapper;
import br.com.fiap.especialista.infra.addapter.outbound.persistent.repository.AddressJPARepository;
import br.com.fiap.especialista.infra.addapter.outbound.persistent.repository.EspecialistaJPARepository;
import br.com.fiap.especialista.infra.addapter.outbound.persistent.repository.EspecializacaoJPARepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EspecialistaConfig {

    @Bean
    Cadastrar cadastrar(EspecialistaPort especialistaPort) {
        return new Cadastrar(especialistaPort);
    }

    @Bean
    Atualizar atualizar(EspecialistaPort especialistaPort) {
        return new Atualizar(especialistaPort);
    }

    @Bean
    Buscar buscar(EspecialistaPort especialistaPort) {
        return new Buscar(especialistaPort);
    }

    @Bean
    Desativar desativar(EspecialistaPort especialistaPort) {
        return new Desativar(especialistaPort);
    }

    @Bean
    Localizar localizar(EspecialistaPort especialistaPort) {
        return new Localizar(especialistaPort);
    }

    @Bean
    Examinar examinar(EspecialistaPort especialistaPort) {
        return new Examinar(especialistaPort);
    }

    @Bean
    Listar listar(EspecialistaPort especialistaPort) {
        return new Listar(especialistaPort);
    }

    @Bean
    EspecialistaPort especialistaPort(EspecialistaRepository especialistaRepository) {
        return new EspecialistaService(especialistaRepository);
    }

    @Bean
    EspecialistaRepository especialistaRepository(IEspecialistaMapper especialistaMapper, AddressJPARepository addressJPARepository, EspecialistaJPARepository especialistaJPARepository, EspecializacaoJPARepository especializacaoJPARepository) {
        return new EspecialistaImplRepository(especialistaMapper, addressJPARepository,  especialistaJPARepository, especializacaoJPARepository);
    }

    @Bean
    IAddressMapper addressMapper(EspecialistaFactory especialistaFactory, AddressFactory addressFactory, EspecializacaoFactory especializacaoFactory) {
        return new Mapper(especialistaFactory, addressFactory, especializacaoFactory);
    }

    @Bean
    IEspecialistaMapper especialistaMapper(EspecialistaFactory especialistaFactory, AddressFactory addressFactory, EspecializacaoFactory especializacaoFactory) {
        return new Mapper(especialistaFactory, addressFactory, especializacaoFactory);
    }

    @Bean
    IEspecializacaoMapper especializacaoMapper(EspecialistaFactory especialistaFactory, AddressFactory addressFactory, EspecializacaoFactory especializacaoFactory) {
        return new Mapper(especialistaFactory, addressFactory, especializacaoFactory);
    }

    @Bean
    EspecializacaoFactory especializacaoFactory() {
        return new DefaultEspecializacaoFactory();
    }

    @Bean
    EspecialistaFactory especialistaFactory() {
        return new DefaultEspecialistaFactory();
    }

    @Bean
    AddressFactory addressFactory() {
        return new DefaultAddressFactory();
    }
}
