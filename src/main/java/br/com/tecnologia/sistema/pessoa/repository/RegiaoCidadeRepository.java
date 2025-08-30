package br.com.tecnologia.sistema.pessoa.repository;

import br.com.tecnologia.sistema.pessoa.model.RegiaoCidadeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RegiaoCidadeRepository extends JpaRepository<RegiaoCidadeEntity, Long> {

    RegiaoCidadeEntity findByRecCodigoIbge(Integer recCodigoIbge);
}
