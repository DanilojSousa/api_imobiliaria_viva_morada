package br.com.tecnologia.sistema.pessoa.repository;

import br.com.tecnologia.sistema.pessoa.dto.EnderecoDTO;
import br.com.tecnologia.sistema.pessoa.model.EnderecoEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EnderecoRepository extends JpaRepository<EnderecoEntity, Long> {
    @Query(" SELECT new br.com.tecnologia.sistema.pessoa.dto.EnderecoDTO(e)" +
            " FROM EnderecoEntity e " +
            " WHERE e.cidade.cidCodigo = :cidCodigo ")
    List<EnderecoDTO> getAllPorCidCodigo(Long cidCodigo);

    @Query(" SELECT new br.com.tecnologia.sistema.pessoa.dto.EnderecoDTO(e)" +
            " FROM EnderecoEntity e " +
            " WHERE exists(select i from ImovelEntity i " +
            " WHERE i.endereco.endCodigo = e.endCodigo " +
            " AND i.imvAtivo = true) order by e.endEndereco asc ")
    List<EnderecoDTO> getAllPorImovelAtivo();

    @Query("SELECT new br.com.tecnologia.sistema.pessoa.dto.EnderecoDTO(e) " +
            " FROM EnderecoEntity e " +
            " WHERE e.endCodigo > 0 " +
            " ORDER BY e.endCodigo ASC ")
    Page<EnderecoDTO> getAllPaginado(Pageable pageable);

    @Query("SELECT new br.com.tecnologia.sistema.pessoa.dto.EnderecoDTO(e) " +
            "FROM EnderecoEntity e " +
            "WHERE (:endCodigo IS NOT NULL AND e.endCodigo = :endCodigo) " +
            "ORDER BY e.endCodigo ASC")
    Page<EnderecoDTO> getAllPaginado(Pageable pageable,
                                     Long endCodigo);

    @Query("SELECT new br.com.tecnologia.sistema.pessoa.dto.EnderecoDTO(e) " +
            "FROM EnderecoEntity e " +
            "WHERE ((:pesquisa IS NOT NULL AND LOWER(e.endEndereco) LIKE CONCAT('%', LOWER(:pesquisa), '%'))" +
            "OR (:pesquisa IS NOT NULL AND LOWER(e.cidade.cidDescricao) LIKE CONCAT('%', LOWER(:pesquisa), '%')) " +
            "OR (:pesquisa IS NOT NULL AND LOWER(e.endBairro) LIKE CONCAT('%', LOWER(:pesquisa), '%'))" +
            "OR (:pesquisa IS NOT NULL AND LOWER(e.cidade.estado.estSigla) LIKE CONCAT('%', LOWER(:pesquisa), '%'))) " +
            "ORDER BY e.endCodigo ASC")
    Page<EnderecoDTO> getAllPaginado(Pageable pageable,
                                     String pesquisa);

    @Query(" SELECT new br.com.tecnologia.sistema.pessoa.dto.EnderecoDTO(e)" +
            " FROM EnderecoEntity e " +
            " WHERE e.endCodigo > 0 order by e.endEndereco asc ")
    List<EnderecoDTO> getAll();
}
