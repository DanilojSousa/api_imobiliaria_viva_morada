package br.com.tecnologia.sistema.pessoa.repository;

import br.com.tecnologia.sistema.pessoa.model.RedeSocialEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface RedeSocialRepository extends JpaRepository<RedeSocialEntity, Long> {

    @Query("SELECT rs FROM RedeSocialEntity rs " +
            " INNER JOIN UsuarioRedeSocialEntity urs ON urs.redeSocial.rsoCodigo = rs.rsoCodigo " +
            " AND urs.usuario.usrCodigo = :usrCodigo")
    RedeSocialEntity getByUsrCodigo(Long usrCodigo);

    @Query("SELECT rs FROM RedeSocialEntity rs " +
            " INNER JOIN EmpresaRedeSocialEntity ers ON ers.redeSocial.rsoCodigo = rs.rsoCodigo " +
            " AND ers.empresa.empCodigo = :empCodigo")
    RedeSocialEntity getByIdPorEmpCodigo(Long empCodigo);
}
