package br.com.fiap.especialista.infra.addapter.outbound.persistent.repository;

import br.com.fiap.especialista.infra.addapter.outbound.persistent.entity.AddressEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AddressJPARepository extends JpaRepository<AddressEntity, String> {
}
