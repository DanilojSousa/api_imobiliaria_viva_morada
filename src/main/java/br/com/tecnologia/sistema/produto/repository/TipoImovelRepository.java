package br.com.tecnologia.sistema.produto.repository;

import br.com.tecnologia.sistema.produto.dto.TipoImovelDTO;
import br.com.tecnologia.sistema.produto.model.TipoImovelEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TipoImovelRepository extends JpaRepository<TipoImovelEntity, Long> {

    @Query(" SELECT new br.com.tecnologia.sistema.produto.dto.TipoImovelDTO(ti)" +
            " FROM TipoImovelEntity ti " +
            " WHERE exists(select i from ImovelEntity i " +
            " WHERE i.tipoImovel.tpiCodigo = ti.tpiCodigo " +
            " AND i.imvAtivo = true) order by ti.tpiDescricao asc ")
    List<TipoImovelDTO> getAllPorImovelAtivo();

    @Query(" SELECT new br.com.tecnologia.sistema.produto.dto.TipoImovelDTO(e)" +
            " FROM TipoImovelEntity e " +
            " WHERE e.tpiCodigo > 0 order by e.tpiCodigo asc ")
    Page<TipoImovelDTO> getAllPaginado(Pageable pageable);

    @Query(" SELECT new br.com.tecnologia.sistema.produto.dto.TipoImovelDTO(e)" +
            " FROM TipoImovelEntity e " +
            " WHERE e.tpiCodigo > 0 order by e.tpiDescricao asc ")
    List<TipoImovelDTO> getAll();
}
