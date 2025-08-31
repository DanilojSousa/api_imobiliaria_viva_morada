package br.com.tecnologia.sistema.geral.repository;

import br.com.tecnologia.sistema.geral.dto.EmpresaDTO;
import br.com.tecnologia.sistema.geral.dto.EmpresaEnderecoDTO;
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
            " WHERE e.situacao.stcCodigo = 1 ")
    List<EmpresaDTO> getByAtivo(Pageable pageable);

    @Query("SELECT new br.com.tecnologia.sistema.geral.dto.EmpresaDTO(e, ec.contato, ers.redeSocial, ee.email, eed.endereco) " +
            " FROM EmpresaEntity e " +
            " INNER JOIN EmpresaContatoEntity ec ON ec.empresa.empCodigo = e.empCodigo " +
            " INNER JOIN EmpresaRedeSocialEntity ers ON ers.empresa.empCodigo = e.empCodigo " +
            " INNER JOIN EmpresaEmailEntity ee on ee.empresa.empCodigo = e.empCodigo " +
            " INNER JOIN EmpresaEnderecoEntity eed on eed.empresa.empCodigo = e.empCodigo " +
            " WHERE e.situacao.stcCodigo = 1")
    List<EmpresaDTO> getByAtivoCompleto(Pageable pageable);

    @Query("SELECT e.empLogo FROM EmpresaEntity e " +
           "WHERE e.empCodigo = :empCodigo")
    byte[] getByImagem(Long empCodigo);

    @Query("SELECT e.empIcone FROM EmpresaEntity e " +
            "WHERE e.empCodigo = :empCodigo")
    byte[] getByIcone(Integer empCodigo);

    @Query("SELECT new br.com.tecnologia.sistema.geral.dto.EmpresaEnderecoDTO(en.endereco, co.contato, em.email)" +
            " FROM EmpresaEntity e " +
            " INNER JOIN EmpresaEnderecoEntity en ON en.empresa.empCodigo = e.empCodigo" +
            " INNER JOIN EmpresaContatoEntity co ON co.empresa.empCodigo = e.empCodigo " +
            " INNER JOIN EmpresaEmailEntity em ON em.empresa.empCodigo = e.empCodigo " +
            " WHERE e.situacao.stcCodigo = 1 ")
    EmpresaEnderecoDTO getByEmpresaEndereco();

    @Query("SELECT e.empLogo FROM EmpresaEntity e " +
           " WHERE e.situacao.stcCodigo = 1 ")
    List<byte[]> getByImagemEmresaAtivo(Pageable pageable);

    @Query("SELECT e.empIcone FROM EmpresaEntity e " +
            " WHERE e.situacao.stcCodigo = 1 ")
    List<byte[]> getByIconeEmresaAtivo(Pageable pageable);
}
