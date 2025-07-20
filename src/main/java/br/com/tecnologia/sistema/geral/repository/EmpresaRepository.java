package br.com.tecnologia.sistema.geral.repository;

import br.com.tecnologia.sistema.geral.dto.EmpresaDTO;
import br.com.tecnologia.sistema.geral.model.EmpresaEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmpresaRepository extends JpaRepository<EmpresaEntity, Long> {

    @Query("SELECT new br.com.tecnologia.sistema.geral.dto.EmpresaDTO(e, ec.contato, ers.redeSocial, ee.email, eed.endereco) " +
            " FROM EmpresaEntity e " +
            " INNER JOIN EmpresaContatoEntity ec ON ec.empresa.empCodigo = e.empCodigo " +
            " INNER JOIN EmpresaRedeSocialEntity ers ON ers.empresa.empCodigo = e.empCodigo " +
            " INNER JOIN EmpresaEmailEntity ee on ee.empresa.empCodigo = e.empCodigo " +
            " INNER JOIN EmpresaEnderecoEntity eed on eed.empresa.empCodigo = e.empCodigo " +
            " WHERE e.empCodigo = :empCodigo")
    EmpresaDTO getByIdDto(Long empCodigo);

    @Query(" SELECT new br.com.tecnologia.sistema.geral.dto.EmpresaDTO(e)" +
            " FROM EmpresaEntity e " +
            " WHERE e.empCodigo > 0 order by e.empCodigo asc ")
    Page<EmpresaDTO> getAllPaginado(Pageable pageable);

    @Query(" SELECT new br.com.tecnologia.sistema.geral.dto.EmpresaDTO(e)" +
            " FROM EmpresaEntity e " +
            " WHERE e.empCodigo > 0 order by e.empRazaoSocial asc ")
    List<EmpresaDTO> getAll();

    @Query("SELECT new br.com.tecnologia.sistema.geral.dto.EmpresaDTO(e) " +
            " FROM EmpresaEntity e " +
            " WHERE e.situacao.stcCodigo = 1")
    List<EmpresaDTO> getByAtivo();

    @Query("SELECT new br.com.tecnologia.sistema.geral.dto.EmpresaDTO(e, ec.contato, ers.redeSocial, ee.email, eed.endereco) " +
            " FROM EmpresaEntity e " +
            " INNER JOIN EmpresaContatoEntity ec ON ec.empresa.empCodigo = e.empCodigo " +
            " INNER JOIN EmpresaRedeSocialEntity ers ON ers.empresa.empCodigo = e.empCodigo " +
            " INNER JOIN EmpresaEmailEntity ee on ee.empresa.empCodigo = e.empCodigo " +
            " INNER JOIN EmpresaEnderecoEntity eed on eed.empresa.empCodigo = e.empCodigo " +
            " WHERE e.situacao.stcCodigo = 1")
    List<EmpresaDTO> getByAtivoCompleto();

    @Query("SELECT e.empLogo FROM EmpresaEntity e " +
           "WHERE e.empCodigo = :empCodigo")
    byte[] getByImagem(Integer empCodigo);

    @Query("SELECT e.empIcone FROM EmpresaEntity e " +
            "WHERE e.empCodigo = :empCodigo")
    byte[] getByIcone(Integer empCodigo);
}
