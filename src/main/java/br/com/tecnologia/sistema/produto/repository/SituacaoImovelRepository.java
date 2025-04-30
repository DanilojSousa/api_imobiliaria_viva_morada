package br.com.tecnologia.sistema.produto.repository;

import br.com.tecnologia.sistema.produto.dto.SituacaoImovelDTO;
import br.com.tecnologia.sistema.produto.model.SituacaoImovelEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SituacaoImovelRepository extends JpaRepository<SituacaoImovelEntity, Long> {

    @Query(" SELECT new br.com.tecnologia.sistema.produto.dto.SituacaoImovelDTO(e)" +
            " FROM SituacaoImovelEntity e " +
            " WHERE e.stiCodigo > 0 order by e.stiCodigo asc ")
    Page<SituacaoImovelDTO> getAllPaginado(Pageable pageable);

    @Query(" SELECT new br.com.tecnologia.sistema.produto.dto.SituacaoImovelDTO(e)" +
            " FROM SituacaoImovelEntity e " +
            " WHERE e.stiCodigo > 0 order by e.stiDescricao asc ")
    List<SituacaoImovelDTO> getAll();
}
