package br.com.tecnologia.sistema.pessoa.repository;

import br.com.tecnologia.sistema.pessoa.model.RegiaoEstadoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RegiaoEstadoRepository extends JpaRepository<RegiaoEstadoEntity, Long> {
    RegiaoEstadoEntity findByReeCodigoIbge(Integer reeCodigoIbge);
}
