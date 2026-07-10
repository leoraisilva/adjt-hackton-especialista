package br.com.fiap.especialista.infra.addapter.outbound.persistent.repository;

import br.com.fiap.especialista.infra.addapter.outbound.persistent.entity.EspecialistaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EspecialistaJPARepository extends JpaRepository<EspecialistaEntity, String> {
}
