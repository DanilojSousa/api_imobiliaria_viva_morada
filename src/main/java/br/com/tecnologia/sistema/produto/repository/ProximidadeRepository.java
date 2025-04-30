package br.com.tecnologia.sistema.produto.repository;

import br.com.tecnologia.sistema.produto.dto.ProximidadeDTO;
import br.com.tecnologia.sistema.produto.model.ProximidadeEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProximidadeRepository extends JpaRepository<ProximidadeEntity, Long> {

    @Query(" SELECT new br.com.tecnologia.sistema.produto.dto.ProximidadeDTO(p)" +
            " FROM ProximidadeEntity p " +
            " WHERE exists(SELECT ip FROM ImovelProximidadeEntity ip " +
            " WHERE ip.imovel.imvCodigo = :imvCodigo " +
            " AND ip.proximidade.prxCodigo = p.prxCodigo ) order by p.prxDescricao asc ")
    List<ProximidadeDTO> getAllPorImvCodigo(Long imvCodigo);

    @Query(" SELECT new br.com.tecnologia.sistema.produto.dto.ProximidadeDTO(p)" +
            " FROM ProximidadeEntity p " +
            " WHERE p.prxCodigo > 0 order by p.prxDescricao asc ")
    List<ProximidadeDTO> getAll();

    @Query(" SELECT new br.com.tecnologia.sistema.produto.dto.ProximidadeDTO(p)" +
            " FROM ProximidadeEntity p " +
            " WHERE p.prxCodigo > 0 order by p.prxCodigo asc ")
    Page<ProximidadeDTO> getAllPaginado(Pageable pageable);
}

