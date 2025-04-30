package br.com.tecnologia.sistema.geral.repository;

import br.com.tecnologia.sistema.geral.model.EmpresaContatoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface EmpresaContatoRepository extends JpaRepository<EmpresaContatoEntity, Long> {

    @Query("SELECT ec FROM EmpresaContatoEntity ec" +
            " WHERE ec.empresa.empCodigo = :empCodigo ")
    EmpresaContatoEntity getByPorUsrCodigo(Long empCodigo);
}
