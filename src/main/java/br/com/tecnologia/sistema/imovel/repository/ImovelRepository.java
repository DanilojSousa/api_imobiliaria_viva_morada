package br.com.tecnologia.sistema.imovel.repository;

import br.com.tecnologia.sistema.imovel.dto.*;
import br.com.tecnologia.sistema.imovel.model.ImovelEntity;
import br.com.tecnologia.sistema.imovel.model.NegocioEntity;
import br.com.tecnologia.sistema.imovel.model.TipoImovelEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;

@Repository
public interface ImovelRepository extends JpaRepository<ImovelEntity, Long> {

    @Query("SELECT new br.com.tecnologia.sistema.imovel.dto.ImovelCardDTO(i, ii.imagens.imgCodigo) " +
            " FROM ImovelEntity i " +
            " inner join ImovelImagensEntity ii on ii.imovel.imvCodigo = i.imvCodigo " +
            " WHERE i.imvAtivo = true AND i.imvDestaque = true AND ii.imiPrincipal = true")
    Page<ImovelCardDTO>getAllDestaque(Pageable pageable);
    @Query("SELECT new br.com.tecnologia.sistema.imovel.dto.ImovelCardDTO(i, ii.imagens.imgCodigo) " +
            " FROM ImovelEntity i " +
            " inner join ImovelImagensEntity ii on ii.imovel.imvCodigo = i.imvCodigo " +
            " WHERE i.imvAtivo = true AND ii.imiPrincipal = true order by i.imvData desc")
    Page<ImovelCardDTO> getAllLancamento(Pageable pageable);
    @Query("SELECT new br.com.tecnologia.sistema.imovel.dto.ImovelDTO(i)" +
            " FROM ImovelEntity i " +
            " WHERE i.imvAtivo = true" +
            " AND (:ngcCodigo IS NULL OR i.negocio.ngcCodigo = :ngcCodigo) " +
            " AND (:tpiCodigo IS NULL OR i.tipoImovel.tpiCodigo in (:tpiCodigo)) " +
            " AND (:stiCodigo IS NULL OR i.situacaoImovel.stiCodigo in (:stiCodigo)) " +
            " AND (:valorMinimo IS NULL OR i.imvValor >= :valorMinimo) " +
            " AND (:valorMaximo IS NULL OR i.imvValor <= :valorMaximo) " +
            " AND (:cidCodigo IS NULL OR i.endereco.cidade.cidCodigo = :cidCodigo) " +
            " AND (:endCodigo IS NULL OR i.endereco.endCodigo in (:endCodigo)) " +
            " AND (:conCodigo IS NULL OR exists " +
            "         (select c from CondominioEntity c " +
            "          where c.conCodigo = :conCodigo " +
            "          and c.endereco.endCodigo = i.endereco.endCodigo)) " +
            " AND (:imvDormitorio IS NULL OR i.imvDormitorio = :imvDormitorio)" +
            " AND (:imvSuite IS NULL OR i.imvSuite = :imvSuite )" +
            " AND (:imvGaragem IS NULL OR i.imvGaragem = :imvGaragem )" +
            " AND (:imvMinhaCasaMinhaVida IS NULL OR i.imvMinhaCasaMinhaVida = :imvMinhaCasaMinhaVida )" +
            " AND (:imvMobiliado IS NULL OR i.imvMobiliado = :imvMobiliado )" +
            " AND (:lcpCodigo IS NULL OR i.localizacaoPraia.lcpCodigo = :lcpCodigo )" +
            " AND (:imvAceitaFinanciamento IS NULL OR i.imvAceitaFinanciamento = :imvAceitaFinanciamento )" +
            " AND (:areaTotalMinimo IS NULL OR i.imvAreaTotal >= :areaTotalMinimo) " +
            " AND (:areaTotalMaximo IS NULL OR i.imvAreaTotal <= :areaTotalMaximo) " +
            " AND (:imvDestaque IS NULL OR i.imvDestaque = :imvDestaque) ")
    Page<ImovelDTO> getAllFilter(Long ngcCodigo, List<Long> tpiCodigo, List<Long> stiCodigo,
                                 Double valorMinimo, Double valorMaximo,
                                 Long cidCodigo, List<Long> endCodigo,
                                 List<Long> conCodigo, Integer imvDormitorio,
                                 Integer imvSuite, Integer imvGaragem,
                                 Boolean imvMinhaCasaMinhaVida, Boolean imvMobiliado,
                                 Long lcpCodigo, Boolean imvAceitaFinanciamento,
                                 Double areaTotalMaximo, Double areaTotalMinimo,
                                 Boolean imvDestaque, Pageable pageable);
    @Query("SELECT DISTINCT i.negocio " +
            " FROM ImovelEntity i " +
            " WHERE i.imvAtivo = true ")
    List<NegocioEntity> getAllNegocio();

    @Query("SELECT DISTINCT i.tipoImovel " +
            " FROM ImovelEntity i " +
            " WHERE i.imvAtivo = true ")
    List<TipoImovelEntity> getAllTipoImovel();

    @Query("SELECT new br.com.tecnologia.sistema.imovel.dto.ImovelOportunidadeDTO(i, ii.imagens.imgCodigo) " +
            " FROM ImovelEntity i " +
            " inner join ImovelImagensEntity ii on ii.imovel.imvCodigo = i.imvCodigo " +
            " WHERE i.imvAtivo = true " +
            " AND ii.imiPrincipal = true " +
            " AND i.negocio.ngcCodigo = 1 " +
            " order by i.imvValor asc")
    Page<ImovelOportunidadeDTO> getAllOportunidade(Pageable pageable);

    @Query("SELECT new br.com.tecnologia.sistema.imovel.dto.ImovelDTO(i)" +
            " FROM ImovelEntity i " +
            " ORDER BY i.imvCodigo asc")
    Page<ImovelDTO> getAll(Pageable pageable);

    @Query("SELECT new br.com.tecnologia.sistema.imovel.dto.ImovelDTO(i)" +
            " FROM ImovelEntity i " +
            " WHERE i.imvCodigo = :imvCodigo")
    ImovelDTO getByIdDTO(Long imvCodigo);

    @Query("SELECT new br.com.tecnologia.sistema.imovel.dto.ImovelCardDTO(i, ii.imagens.imgCodigo) " +
            " FROM ImovelEntity i " +
            " inner join ImovelImagensEntity ii on ii.imovel.imvCodigo = i.imvCodigo " +
            " WHERE i.imvAtivo = true AND ii.imiPrincipal = true order by i.imvData desc")
    Page<ImovelCardDTO> getAllCard(Pageable pageable);

    @Query("SELECT new br.com.tecnologia.sistema.imovel.dto.ImovelDTO(i) " +
            "FROM ImovelEntity i " +
            "WHERE (:user = false OR i.usuario.usrCodigo = :usrCodigo) ")
    Page<ImovelDTO> filterImovelDetalhe(Pageable pageable, Long usrCodigo, Boolean user);
    @Query("SELECT new br.com.tecnologia.sistema.imovel.dto.ImovelDTO(i) " +
            "FROM ImovelEntity i " +
            "WHERE (:user = false OR i.usuario.usrCodigo = :usrCodigo) " +
            "AND (:imvCodigo IS NOT NULL AND i.imvCodigo = :imvCodigo) " )
    Page<ImovelDTO> filterImovelDetalhe(Pageable pageable, Long usrCodigo, Boolean user, Long imvCodigo);
    @Query("SELECT new br.com.tecnologia.sistema.imovel.dto.ImovelDTO(i) " +
            "FROM ImovelEntity i " +
            "WHERE (:user = false OR i.usuario.usrCodigo = :usrCodigo) " +
            "AND (:imvDescricao IS NOT NULL AND LOWER(i.imvDescricao) LIKE LOWER(CONCAT('%', :imvDescricao, '%'))) ")
    Page<ImovelDTO> filterImovelDetalhe(Pageable pageable, Long usrCodigo, Boolean user, String imvDescricao);

    @Query("SELECT new br.com.tecnologia.sistema.imovel.dto.ImovelDashboardDTO(" +
            " sum(CASE WHEN i.imvAtivo = true THEN i.imvVisualizacao ELSE 0 END), " +
            " sum(CASE WHEN i.imvAtivo = true THEN i.imvFavorito ELSE 0 END), " +
            " sum(CASE WHEN i.imvAtivo = true THEN i.imvCompartilhamento ELSE 0 END)," +
            " COUNT(i), " +
            " SUM(CASE WHEN i.imvAtivo = true THEN 1 ELSE 0 END), " +
            " SUM(CASE WHEN i.imvAtivo = false THEN 1 ELSE 0 END)) " +
            " FROM ImovelEntity i" +
            "   WHERE (:usrCodigo IS NULL OR i.usuario.usrCodigo = :usrCodigo)")
    ImovelDashboardDTO getDadosDashboard(Long usrCodigo);

    @Query("SELECT new br.com.tecnologia.sistema.imovel.dto.ImovelDetalheDashboardDTO(i) " +
            " FROM ImovelEntity i " +
            " WHERE i.imvFavorito > 0 " +
            " AND i.imvAtivo = true " +
            " AND (:usrCodigo IS NULL OR i.usuario.usrCodigo = :usrCodigo)")
    Page<ImovelDetalheDashboardDTO> getAllFavorito(Pageable pageable, Long usrCodigo);
    @Query("SELECT new br.com.tecnologia.sistema.imovel.dto.ImovelDetalheDashboardDTO(i) " +
            " FROM ImovelEntity i " +
            " WHERE i.imvCompartilhamento > 0 " +
            " AND i.imvAtivo = true " +
            " AND (:usrCodigo IS NULL OR i.usuario.usrCodigo = :usrCodigo)")
    Page<ImovelDetalheDashboardDTO> getAllCompartilhamento(Pageable pageable, Long usrCodigo);
    @Query("SELECT new br.com.tecnologia.sistema.imovel.dto.ImovelDetalheDashboardDTO(i) " +
            " FROM ImovelEntity i " +
            " WHERE i.imvVisualizacao > 0 " +
            " AND i.imvAtivo = true " +
            " AND (:usrCodigo IS NULL OR i.usuario.usrCodigo = :usrCodigo)")
    Page<ImovelDetalheDashboardDTO> getAllVisualizacao(Pageable pageable, Long usrCodigo);
    @Query("SELECT new br.com.tecnologia.sistema.imovel.dto.ImovelDetalheDashboardDTO(i) " +
            " FROM ImovelEntity i " +
            " WHERE (:usrCodigo IS NULL OR i.usuario.usrCodigo = :usrCodigo)")
    Page<ImovelDetalheDashboardDTO> getAllTotal(Pageable pageable, Long usrCodigo);

    @Query("SELECT new br.com.tecnologia.sistema.imovel.dto.ImovelDetalheDashboardDTO(i) " +
            " FROM ImovelEntity i " +
            " WHERE i.imvAtivo = true " +
            " AND (:usrCodigo IS NULL OR i.usuario.usrCodigo = :usrCodigo)")
    Page<ImovelDetalheDashboardDTO> getAllAtivo(Pageable pageable, Long usrCodigo);
    @Query("SELECT new br.com.tecnologia.sistema.imovel.dto.ImovelDetalheDashboardDTO(i) " +
            " FROM ImovelEntity i " +
            " WHERE i.imvAtivo = false " +
            " AND (:usrCodigo IS NULL OR i.usuario.usrCodigo = :usrCodigo)")
    Page<ImovelDetalheDashboardDTO> getAllInativo(Pageable pageable, Long usrCodigo);
}
