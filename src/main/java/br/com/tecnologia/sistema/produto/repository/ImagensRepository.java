package br.com.tecnologia.sistema.produto.repository;

import br.com.tecnologia.sistema.produto.dto.ImagensCodigoDTO;
import br.com.tecnologia.sistema.produto.dto.ImagensDTO;
import br.com.tecnologia.sistema.produto.model.ImagensEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ImagensRepository extends JpaRepository<ImagensEntity, Long> {
    @Query("SELECT new br.com.tecnologia.sistema.produto.dto.ImagensDTO(i) " +
            " FROM ImagensEntity i " +
            " inner join ImovelImagensEntity ii on ii.imagens.imgCodigo = imgCodigo " +
            " WHERE ii.imovel.imvCodigo = :imvCodigo order by i.imgPrincipal desc")
    List<ImagensDTO> getAllPorImvCodigoDTO(Long imvCodigo);

    @Query("SELECT i FROM ImagensEntity i " +
            " inner join ImovelImagensEntity ii on ii.imagens.imgCodigo = imgCodigo " +
            " WHERE ii.imovel.imvCodigo = :imvCodigo order by i.imgPrincipal desc")
    List<ImagensEntity> getAllPorImvCodigo(Long imvCodigo);

    @Query("SELECT new br.com.tecnologia.sistema.produto.dto.ImagensCodigoDTO(i.imgCodigo) " +
            " FROM ImagensEntity i " +
            " inner join ImovelImagensEntity ii on ii.imagens.imgCodigo = imgCodigo " +
            " WHERE ii.imovel.imvCodigo = :imvCodigo order by i.imgPrincipal desc")
    List<ImagensCodigoDTO> getPorImvCodigo(Long imvCodigo);

    @Query("SELECT i.imgImagem " +
            " FROM ImagensEntity i " +
            " WHERE i.imgCodigo = :imgCodigo ")
    byte[] getImagemPorImvCodigo(Long imgCodigo);
}
