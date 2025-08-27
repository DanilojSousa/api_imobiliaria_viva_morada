package br.com.tecnologia.sistema.imovel.repository;

import br.com.tecnologia.sistema.imovel.dto.ImagensCodigoDTO;
import br.com.tecnologia.sistema.imovel.dto.ImagensDTO;
import br.com.tecnologia.sistema.imovel.model.ImagensEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ImagensRepository extends JpaRepository<ImagensEntity, Long> {
    @Query("SELECT new br.com.tecnologia.sistema.imovel.dto.ImagensDTO(ii) " +
            " FROM ImagensEntity i " +
            " inner join ImovelImagensEntity ii on ii.imagens.imgCodigo = imgCodigo " +
            " WHERE ii.imovel.imvCodigo = :imvCodigo order by ii.imiPrincipal desc")
    List<ImagensDTO> getAllPorImvCodigoDTO(Long imvCodigo);

    @Query("SELECT i FROM ImagensEntity i " +
            " inner join ImovelImagensEntity ii on ii.imagens.imgCodigo = imgCodigo " +
            " WHERE ii.imovel.imvCodigo = :imvCodigo order by ii.imiPrincipal desc")
    List<ImagensEntity> getAllPorImvCodigo(Long imvCodigo);

    @Query("SELECT new br.com.tecnologia.sistema.imovel.dto.ImagensCodigoDTO(i.imgCodigo) " +
            " FROM ImagensEntity i " +
            " inner join ImovelImagensEntity ii on ii.imagens.imgCodigo = imgCodigo " +
            " WHERE ii.imovel.imvCodigo = :imvCodigo order by ii.imiPrincipal desc")
    List<ImagensCodigoDTO> getPorImvCodigo(Long imvCodigo);

    @Query("SELECT i.imgImagem " +
            " FROM ImagensEntity i " +
            " WHERE i.imgCodigo = :imgCodigo ")
    byte[] getImagemPorImgCodigo(Long imgCodigo);

}
