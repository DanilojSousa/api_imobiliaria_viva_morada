package br.com.tecnologia.sistema.produto.repository;

import br.com.tecnologia.sistema.produto.dto.AreaLazerDTO;
import br.com.tecnologia.sistema.produto.model.AreaLazerEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AreaLazerRepository extends JpaRepository<AreaLazerEntity, Long> {
    @Query(" SELECT new br.com.tecnologia.sistema.produto.dto.AreaLazerDTO(a)" +
            " FROM AreaLazerEntity a " +
            " WHERE exists(SELECT ia FROM ImovelAreaLazerEntity ia " +
            " WHERE ia.imovel.imvCodigo = :imvCodigo " +
            " AND ia.areaLazer.arlCodigo = a.arlCodigo) order by a.arlDescricao asc ")
    List<AreaLazerDTO> getAllPorImvCodigo(Long imvCodigo);

    @Query(" SELECT new br.com.tecnologia.sistema.produto.dto.AreaLazerDTO(a)" +
            " FROM AreaLazerEntity a " +
            " WHERE a.arlCodigo > 0 order by a.arlDescricao asc ")
    List<AreaLazerDTO> getAll();

    @Query(" SELECT new br.com.tecnologia.sistema.produto.dto.AreaLazerDTO(a)" +
            " FROM AreaLazerEntity a " +
            " WHERE a.arlCodigo > 0 order by a.arlCodigo asc ")
    Page<AreaLazerDTO> getAllPaginado(Pageable pageable);
}
