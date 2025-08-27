package br.com.tecnologia.sistema.geral.service;

import br.com.tecnologia.sistema.acesso.model.UsuarioEnderecoEntity;
import br.com.tecnologia.sistema.geral.dto.EmpresaEnderecoDTO;
import br.com.tecnologia.sistema.geral.model.EmpresaEnderecoEntity;
import br.com.tecnologia.sistema.geral.model.EmpresaEntity;
import br.com.tecnologia.sistema.geral.repository.EmpresaEnderecoRepository;
import br.com.tecnologia.sistema.pessoa.model.EnderecoEntity;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.Optional;

@Service
public class EmpresaEnderecoService {

    @Autowired
    private EmpresaEnderecoRepository dao;

    public EmpresaEnderecoEntity salvarEnderecoEmpresa(EnderecoEntity endereco, EmpresaEntity empresa) {
        Objects.requireNonNull(endereco, "Endereço não pode ser null");
        Objects.requireNonNull(empresa, "Empresa não pode ser null");
        try {
            EmpresaEnderecoEntity empEnd = Optional.ofNullable(getByPorUsrCodigo(empresa.getEmpCodigo()))
                                                   .orElseGet(EmpresaEnderecoEntity::new);
            empEnd.setEndereco(endereco);
            empEnd.setEmpresa(empresa);
            return dao.save(empEnd);
        } catch (Exception e) {
            throw new IllegalArgumentException("Erro ao salvar endereco empresa");
        }
    }

    private EmpresaEnderecoEntity getByPorUsrCodigo(Long empCodigo) {
        return dao.getByPorUsrCodigo(empCodigo);
    }

    @Transactional
    public void deleteEmpresa(Long empCodigo) {
        Optional.ofNullable(getByPorUsrCodigo(empCodigo))
                .ifPresentOrElse(
                        dao::delete,
                        () -> {
                            throw new IllegalArgumentException("Erro ao deletar o empresa endereço");
                        }
                );
    }
}
