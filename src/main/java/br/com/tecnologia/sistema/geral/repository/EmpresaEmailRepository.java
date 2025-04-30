package br.com.tecnologia.sistema.geral.repository;

import br.com.tecnologia.sistema.geral.model.EmpresaEmailEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface EmpresaEmailRepository extends JpaRepository<EmpresaEmailEntity, Long> {

    @Query("SELECT ee FROM EmpresaEmailEntity ee" +
            " WHERE ee.empresa.empCodigo = :empCodigo ")
    EmpresaEmailEntity getByPorEmpCodigo(Long empCodigo);
}
