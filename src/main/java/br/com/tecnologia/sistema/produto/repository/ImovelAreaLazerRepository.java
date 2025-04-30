package br.com.tecnologia.sistema.produto.repository;

import br.com.tecnologia.sistema.produto.model.ImovelAreaLazerEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ImovelAreaLazerRepository extends JpaRepository<ImovelAreaLazerEntity, Long> {
    @Query("SELECT ic FROM ImovelAreaLazerEntity ic " +
            " WHERE ic.imovel.imvCodigo = :imvCodigo " +
            " AND ic.areaLazer.arlCodigo = :arlCodigo")
    ImovelAreaLazerEntity getByPorImvCodigoAndArlCodigo(Long imvCodigo, Long arlCodigo);

    @Query("SELECT ic FROM ImovelAreaLazerEntity ic " +
            " WHERE ic.imovel.imvCodigo = :imvCodigo ")
    List<ImovelAreaLazerEntity> getAllPorImvCodigo(Long imvCodigo);
}
