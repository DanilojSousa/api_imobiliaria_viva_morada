package br.com.tecnologia.sistema.pessoa.repository;

import br.com.tecnologia.sistema.pessoa.dto.EstadoCidadeDTO;
import br.com.tecnologia.sistema.pessoa.dto.EstadoDTO;
import br.com.tecnologia.sistema.pessoa.model.EstadoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;

@Repository
public interface EstadoRepository extends JpaRepository<EstadoEntity, Long> {

    @Query(" SELECT new br.com.tecnologia.sistema.pessoa.dto.EstadoCidadeDTO(e)" +
            " FROM EstadoEntity e ")
    List<EstadoCidadeDTO> getAll();

    @Query(" SELECT new br.com.tecnologia.sistema.pessoa.dto.EstadoCidadeDTO(e)" +
            " FROM EstadoEntity e " +
            " WHERE exists(select i from ImovelEntity i " +
            " WHERE i.endereco.cidade.estado.estCodigo = e.estCodigo " +
            " AND i.imvAtivo = true) order by e.estSigla asc ")
    List<EstadoCidadeDTO> getAllPorImvovelAtivo();

    @Query(" SELECT new br.com.tecnologia.sistema.pessoa.dto.EstadoDTO(e)" +
            " FROM EstadoEntity e " +
            " WHERE e.estCodigo > 0 order by e.estSigla asc")
    List<EstadoDTO> getAllDTO();

    EstadoEntity findByEstCodigoIbge(Integer estCodigoIbge);
}
