package br.com.fiap.especialista.infra.addapter.gateway;

import br.com.fiap.especialista.application.domain.Address;
import br.com.fiap.especialista.application.domain.Especialista;
import br.com.fiap.especialista.application.domain.Especializacao;
import br.com.fiap.especialista.application.domain.Status;
import br.com.fiap.especialista.application.usecase.outbound.EspecialistaRepository;
import br.com.fiap.especialista.infra.addapter.inbound.mapper.IAddressMapper;
import br.com.fiap.especialista.infra.addapter.inbound.mapper.IEspecialistaMapper;
import br.com.fiap.especialista.infra.addapter.inbound.mapper.IEspecializacaoMapper;
import br.com.fiap.especialista.infra.addapter.outbound.persistent.entity.AddressEntity;
import br.com.fiap.especialista.infra.addapter.outbound.persistent.entity.EspecialistaEntity;
import br.com.fiap.especialista.infra.addapter.outbound.persistent.entity.EspecializacaoEntity;
import br.com.fiap.especialista.infra.addapter.outbound.persistent.repository.AddressJPARepository;
import br.com.fiap.especialista.infra.addapter.outbound.persistent.repository.EspecialistaJPARepository;
import br.com.fiap.especialista.infra.addapter.outbound.persistent.repository.EspecializacaoJPARepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class EspecialistaImplRepository implements EspecialistaRepository {
    private final IEspecialistaMapper especialistaMapper;
    private final AddressJPARepository addressJPARepository;
    private final EspecialistaJPARepository especialistaJPARepository;
    private final EspecializacaoJPARepository especializacaoJPARepository;

    public EspecialistaImplRepository(IEspecialistaMapper especialistaMapper, AddressJPARepository addressJPARepository, EspecialistaJPARepository especialistaJPARepository, EspecializacaoJPARepository especializacaoJPARepository) {
        this.especialistaMapper = especialistaMapper;
        this.addressJPARepository = addressJPARepository;
        this.especialistaJPARepository = especialistaJPARepository;
        this.especializacaoJPARepository = especializacaoJPARepository;
    }

    @Override
    @Transactional
    public Especialista cadastrar(Especialista especialista) {

        var especialistacaoEntity = especializacaoJPARepository.findById(especialista.getEspecializacao().getIdEspecializacao()).orElse(
                new EspecializacaoEntity(
                        especialista.getEspecializacao().getIdEspecializacao(),
                        especialista.getEspecializacao().getTipo().name(),
                        especialista.getEspecializacao().getArea()
                )
        );
        especialistacaoEntity = especializacaoJPARepository.save(especialistacaoEntity);

        var addressEntity = addressJPARepository.findById(especialista.getEndereco().getCep()).orElse(
                new AddressEntity(
                        especialista.getEndereco().getCep(),
                        especialista.getEndereco().getCodigoMunicipio(),
                        especialista.getEndereco().getLogradouro(),
                        especialista.getEndereco().getComplemento(),
                        especialista.getEndereco().getBairro(),
                        especialista.getEndereco().getLocalidade(),
                        especialista.getEndereco().getEstado(),
                        especialista.getEndereco().getUF()
                )
        );
        addressEntity = addressJPARepository.save(addressEntity);

        var especialistaEntity = new EspecialistaEntity();
        especialistaEntity.setIdEspecialista(UUID.randomUUID().toString());
        especialistaEntity.setCondicao(especialista.getCondicao().name());
        especialistaEntity.setDescricao(especialista.getDescricao());
        especialistaEntity.setNome(especialista.getNome());
        especialistaEntity.setTipo(especialista.getTipo().name());
        especialistaEntity.setEndereco(addressEntity);
        especialistaEntity.setEspecializacao(especialistacaoEntity);
        especialistaEntity.setInicioAtendimento(especialista.getInicioAtendimento());
        especialistaEntity.setFimAtendimento(especialista.getFimAtendimento());
        especialistaEntity.setDisponibilidade(especialista.getDisponibilidade());
        return especialistaMapper.toDomain(especialistaJPARepository.save(especialistaEntity));
    }

    @Override
    public Especialista buscar(String idEspecialista) {
        return especialistaMapper.toDomain(especialistaJPARepository.findById(idEspecialista).orElseThrow(() -> new RuntimeException("Erro ao buscar especialista")));
    }

    @Override
    @Transactional
    public Especialista atualizar(Especialista especialista) {
        var especialistacaoEntity = especializacaoJPARepository.findById(especialista.getEspecializacao().getIdEspecializacao()).orElse(new EspecializacaoEntity());
        especialistacaoEntity.setIdEspecializacao(especialista.getEspecializacao().getIdEspecializacao());
        especialistacaoEntity.setTipo(especialista.getEspecializacao().getTipo().name());
        especialistacaoEntity.setArea(especialista.getEspecializacao().getArea());
        especialistacaoEntity = especializacaoJPARepository.save(especialistacaoEntity);

        var addressEntity = addressJPARepository.findById(especialista.getEndereco().getCep()).orElse(new AddressEntity());
        addressEntity.setCep(especialista.getEndereco().getCep());
        addressEntity.setComplemento(especialista.getEndereco().getComplemento());
        addressEntity.setLogradouro(especialista.getEndereco().getLogradouro());
        addressEntity.setComplemento(especialista.getEndereco().getComplemento());
        addressEntity.setBairro(especialista.getEndereco().getBairro());
        addressEntity.setLocalidade(especialista.getEndereco().getLocalidade());
        addressEntity.setEstado(especialista.getEndereco().getEstado());
        addressEntity.setUf(especialista.getEndereco().getUF());
        addressEntity = addressJPARepository.save(addressEntity);

        var especialistaEntity = especialistaJPARepository.findById(especialista.getIdEspecialista()).orElseThrow(() -> new RuntimeException("Erro ao buscar especialista"));
        especialistaEntity.setCondicao(especialista.getCondicao().name());
        especialistaEntity.setDescricao(especialista.getDescricao());
        especialistaEntity.setNome(especialista.getNome());
        especialistaEntity.setTipo(especialista.getTipo().name());
        especialistaEntity.setEndereco(addressEntity);
        especialistaEntity.setEspecializacao(especialistacaoEntity);
        especialistaEntity.setInicioAtendimento(especialista.getInicioAtendimento());
        especialistaEntity.setFimAtendimento(especialista.getFimAtendimento());
        especialistaEntity.setDisponibilidade(especialista.getDisponibilidade());
        return especialistaMapper.toDomain(especialistaJPARepository.save(especialistaEntity));
    }

    @Override
    @Transactional
    public Especialista desativar(String idEspecialista) {
        var especialistaEntity = especialistaJPARepository.findById(idEspecialista).orElseThrow(() -> new RuntimeException("Erro ao desativar especialista"));
        especialistaEntity.setCondicao(Status.INATIVO.name());
        return especialistaMapper.toDomain(especialistaJPARepository.save(especialistaEntity));
    }

    @Override
    public List<Especialista> listar() {
        return especialistaJPARepository.findAll().stream()
                .map(especialistaMapper::toDomain)
                .toList();
    }

    @Override
    public List<Especialista> localizar(String cep) {
        var addressEntity = addressJPARepository.findById(cep).orElseThrow(() -> new RuntimeException("Erro ao localizar endereco"));
        var especialistas = especialistaJPARepository.findAll();

       var especialistasEntity = especialistas.stream()
                .filter(c -> c.getEndereco().getCep().equals(addressEntity.getCep()))
                .map(especialistaMapper::toDomain)
                .toList();

        if (!especialistasEntity.isEmpty()) return especialistasEntity;

        especialistasEntity = especialistas.stream()
                .filter(c -> c.getEndereco().getBairro().equals(addressEntity.getBairro()))
                .map(especialistaMapper::toDomain)
                .toList();

        if (!especialistasEntity.isEmpty()) return especialistasEntity;

        especialistasEntity = especialistas.stream()
                .filter(c -> c.getEndereco().getCodigoMunicipio().equals(addressEntity.getCodigoMunicipio()))
                .map(especialistaMapper::toDomain)
                .toList();

        if (!especialistasEntity.isEmpty()) return especialistasEntity;

        especialistasEntity = especialistas.stream()
                .filter(c -> c.getEndereco().getUf().equals(addressEntity.getUf()))
                .map(especialistaMapper::toDomain)
                .toList();

        return especialistasEntity;
    }

    @Override
    public List<Especialista> examinar(String especializacao) {
        var especialistaEntity = especialistaJPARepository.findAll();
        return especialistaEntity.stream()
                .filter(e -> e.getEspecializacao().getArea().equals(especializacao))
                .map(especialistaMapper::toDomain)
                .toList();
    }
}
