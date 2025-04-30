package br.com.tecnologia.sistema.geral.repository;

import br.com.tecnologia.sistema.geral.model.EmpresaRedeSocialEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface EmpresaRedeSocialRepository extends JpaRepository<EmpresaRedeSocialEntity, Long> {

    @Query("SELECT ers FROM EmpresaRedeSocialEntity ers" +
            " WHERE ers.empresa.empCodigo = :empCodigo ")
    EmpresaRedeSocialEntity getByPorEmpCodigo(Long empCodigo);
}
