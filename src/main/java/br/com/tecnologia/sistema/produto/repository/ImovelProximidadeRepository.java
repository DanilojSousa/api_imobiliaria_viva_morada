package br.com.tecnologia.sistema.produto.repository;

import br.com.tecnologia.sistema.produto.model.ImovelProximidadeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ImovelProximidadeRepository extends JpaRepository<ImovelProximidadeEntity, Long> {
    @Query("SELECT ip FROM ImovelProximidadeEntity ip " +
            " WHERE ip.imovel.imvCodigo = :imvCodigo " +
            " AND ip.proximidade.prxCodigo = :prxCodigo")
    ImovelProximidadeEntity getByPorImvCodigoAndarlCodigo(Long imvCodigo, Long prxCodigo);

    @Query("SELECT ip FROM ImovelProximidadeEntity ip " +
            " WHERE ip.imovel.imvCodigo = :imvCodigo ")
    List<ImovelProximidadeEntity> getAllPorImvCodigo(Long imvCodigo);
}
