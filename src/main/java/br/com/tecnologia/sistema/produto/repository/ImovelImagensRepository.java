package br.com.tecnologia.sistema.produto.repository;

import br.com.tecnologia.sistema.produto.model.ImovelImagensEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ImovelImagensRepository extends JpaRepository<ImovelImagensEntity, Long> {

    @Query(" SELECT i FROM ImovelImagensEntity i" +
            " WHERE i.imovel.imvCodigo = :imvCodigo ")
    List<ImovelImagensEntity> getAllPorImvCodigo(Long imvCodigo);

    @Query(" SELECT i FROM ImovelImagensEntity i " +
           " where i.imovel.imvCodigo = :imvCodigo " +
           " AND i.imagens.imgCodigo = :imgCodigo ")
    ImovelImagensEntity getByImvCodigoAndImgCodigo(Long imvCodigo, Long imgCodigo);
}
