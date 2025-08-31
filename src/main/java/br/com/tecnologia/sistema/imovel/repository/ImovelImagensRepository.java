package br.com.tecnologia.sistema.imovel.repository;

import br.com.tecnologia.sistema.imovel.dto.ImovelImagensCodigoDTO;
import br.com.tecnologia.sistema.imovel.dto.ImovelImagensDTO;
import br.com.tecnologia.sistema.imovel.model.ImovelImagensEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ImovelImagensRepository extends JpaRepository<ImovelImagensEntity, Long> {

    @Query(" SELECT i FROM ImovelImagensEntity i" +
            " WHERE i.imovel.imvCodigo = :imvCodigo ")
    List<ImovelImagensEntity> getAllPorImvCodigo(Long imvCodigo);

    @Query("SELECT new br.com.tecnologia.sistema.imovel.dto.ImovelImagensDTO(ii) " +
            " FROM ImovelImagensEntity ii " +
            "WHERE ii.imovel.imvCodigo = :imvCodigo " +
            "order by ii.imiPrincipal desc")
    List<ImovelImagensDTO> getAllPorImvCodigoDTO(Long imvCodigo);

    @Query("SELECT new br.com.tecnologia.sistema.imovel.dto.ImovelImagensCodigoDTO(ii.imiCodigo) " +
            " FROM ImovelImagensEntity ii " +
            " WHERE ii.imovel.imvCodigo = :imvCodigo " +
            " order by ii.imiPrincipal desc")
    List<ImovelImagensCodigoDTO> getPorImvCodigo(Long imvCodigo);

    @Query("SELECT ii.imiImagem " +
            " FROM ImovelImagensEntity ii " +
            " WHERE ii.imiCodigo = :imiCodigo ")
    byte[] getImagemPorImiCodigo(Long imiCodigo);
}
