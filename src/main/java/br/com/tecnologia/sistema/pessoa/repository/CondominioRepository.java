package br.com.tecnologia.sistema.pessoa.repository;

import br.com.tecnologia.sistema.pessoa.dto.CondominioDTO;
import br.com.tecnologia.sistema.pessoa.model.CondominioEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;

@Repository
public interface CondominioRepository extends JpaRepository<CondominioEntity, Long> {
    @Query(" SELECT new br.com.tecnologia.sistema.pessoa.dto.CondominioDTO(c)" +
            " FROM CondominioEntity c " +
            " WHERE c.endereco.endCodigo = :endCodigo ")
    List<CondominioDTO> getAllPorEndCodigo(Long endCodigo);

    @Query(" SELECT new br.com.tecnologia.sistema.pessoa.dto.CondominioDTO(c)" +
            " FROM CondominioEntity c " +
            " WHERE c.endereco.endCodigo in (:enderecos) ")
    List<CondominioDTO> getAllPorEnderecos(List<Long> enderecos);

    @Query(" SELECT new br.com.tecnologia.sistema.pessoa.dto.CondominioDTO(c)" +
            " FROM CondominioEntity c " +
            " WHERE exists(select i from ImovelEntity i " +
            " WHERE i.endereco.endCodigo = c.endereco.endCodigo " +
            " AND i.imvAtivo = true) order by c.conDescricao asc ")
    List<CondominioDTO> getAllPorImovelAtivo();

    @Query(" SELECT new br.com.tecnologia.sistema.pessoa.dto.CondominioDTO(c)" +
            " FROM CondominioEntity c " +
            " WHERE c.conCodigo > 0 order by c.conCodigo asc ")
    Page<CondominioDTO> getAllPaginado(Pageable pageable);
}
