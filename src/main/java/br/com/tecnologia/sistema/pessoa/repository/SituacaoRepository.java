package br.com.tecnologia.sistema.pessoa.repository;

import br.com.tecnologia.sistema.pessoa.dto.SituacaoDTO;
import br.com.tecnologia.sistema.pessoa.model.SituacaoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SituacaoRepository extends JpaRepository<SituacaoEntity, Long> {

    @Query(" SELECT new br.com.tecnologia.sistema.pessoa.dto.SituacaoDTO(e)" +
            " FROM SituacaoEntity e " +
            " WHERE e.stcCodigo > 0 order by e.stcCodigo asc ")
    List<SituacaoDTO> getAll();
}
