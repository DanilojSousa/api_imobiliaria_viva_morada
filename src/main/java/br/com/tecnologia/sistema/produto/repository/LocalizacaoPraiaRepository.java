package br.com.tecnologia.sistema.produto.repository;

import br.com.tecnologia.sistema.produto.dto.LocalizacaoPraiaDTO;
import br.com.tecnologia.sistema.produto.model.LocalizacaoPraiaEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LocalizacaoPraiaRepository extends JpaRepository<LocalizacaoPraiaEntity, Long> {
    @Query(" SELECT new br.com.tecnologia.sistema.produto.dto.LocalizacaoPraiaDTO(e)" +
            " FROM LocalizacaoPraiaEntity e " +
            " WHERE e.lcpCodigo > 0 order by e.lcpCodigo asc ")
    Page<LocalizacaoPraiaDTO> getAllPaginado(Pageable pageable);

    @Query(" SELECT new br.com.tecnologia.sistema.produto.dto.LocalizacaoPraiaDTO(e)" +
            " FROM LocalizacaoPraiaEntity e " +
            " WHERE e.lcpCodigo > 0 order by e.lcpDescricao asc ")
    List<LocalizacaoPraiaDTO> getAll();
}
