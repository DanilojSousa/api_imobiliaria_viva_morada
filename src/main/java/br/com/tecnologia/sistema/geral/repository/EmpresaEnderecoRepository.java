package br.com.tecnologia.sistema.geral.repository;

import br.com.tecnologia.sistema.geral.dto.EmpresaEnderecoDTO;
import br.com.tecnologia.sistema.geral.model.EmpresaEnderecoEntity;
import br.com.tecnologia.sistema.geral.model.EmpresaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface EmpresaEnderecoRepository extends JpaRepository<EmpresaEnderecoEntity, Long> {

    @Query("SELECT ee FROM EmpresaEnderecoEntity ee" +
            " WHERE ee.empresa.empCodigo = :empCodigo ")
    EmpresaEnderecoEntity getByPorUsrCodigo(Long empCodigo);

}
