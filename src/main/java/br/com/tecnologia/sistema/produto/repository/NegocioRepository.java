package br.com.tecnologia.sistema.produto.repository;

import br.com.tecnologia.sistema.pessoa.dto.CondominioDTO;
import br.com.tecnologia.sistema.produto.dto.NegocioDTO;
import br.com.tecnologia.sistema.produto.model.NegocioEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NegocioRepository extends JpaRepository<NegocioEntity, Long> {

    @Query(" SELECT new br.com.tecnologia.sistema.produto.dto.NegocioDTO(n)" +
            " FROM NegocioEntity n " +
            " WHERE exists(select i from ImovelEntity i " +
            " WHERE i.negocio.ngcCodigo = n.ngcCodigo " +
            " AND i.imvAtivo = true) order by n.ngcDescricao asc ")
    List<NegocioDTO> getAllPorImovelAtivo();

    @Query(" SELECT new br.com.tecnologia.sistema.produto.dto.NegocioDTO(e)" +
            " FROM NegocioEntity e " +
            " WHERE e.ngcCodigo > 0 order by e.ngcCodigo asc ")
    Page<NegocioDTO> getAllPaginado(Pageable pageable);

    @Query(" SELECT new br.com.tecnologia.sistema.produto.dto.NegocioDTO(e)" +
            " FROM NegocioEntity e " +
            " WHERE e.ngcCodigo > 0 order by e.ngcDescricao asc ")
    List<NegocioDTO> getAll();
}
