package br.com.tecnologia.sistema.acesso.repository;

import br.com.tecnologia.sistema.acesso.model.UsuarioContatoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioContatoRepository extends JpaRepository<UsuarioContatoEntity, Long> {

    @Query(" SELECT uc FROM UsuarioContatoEntity uc " +
            " WHERE uc.usuario.usrCodigo = :usrCodigo ")
    UsuarioContatoEntity getByPorUsrCodigo(Long usrCodigo);
}
