package br.com.tecnologia.sistema.pessoa.repository;

import br.com.tecnologia.sistema.pessoa.dto.CidadeDTO;
import br.com.tecnologia.sistema.pessoa.model.CidadeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CidadeRepository extends JpaRepository<CidadeEntity, Long> {

    @Query(" SELECT new br.com.tecnologia.sistema.pessoa.dto.CidadeDTO(c)" +
            " FROM CidadeEntity c " +
            " WHERE c.estado.estCodigo = :estCodigo " +
            " AND exists(select i from ImovelEntity i " +
            " WHERE i.endereco.cidade.cidCodigo = c.cidCodigo " +
            " AND i.imvAtivo = true) order by c.cidDescricao asc ")
    List<CidadeDTO> getAllPorEstCodigo(Long estCodigo);

    @Query(" SELECT new br.com.tecnologia.sistema.pessoa.dto.CidadeDTO(c)" +
            " FROM CidadeEntity c " +
            " WHERE c.estado.estCodigo = :estCodigo " +
            " order by c.cidDescricao asc ")
    List<CidadeDTO> getAllPorEstCodigoGeral(Long estCodigo);

    CidadeEntity findByCidCodigoIbge(Integer cidCodigoIbge);
}
