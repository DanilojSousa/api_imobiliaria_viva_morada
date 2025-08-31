package br.com.tecnologia.sistema.geral.service;

import br.com.tecnologia.sistema.geral.model.EmpresaEmailEntity;
import br.com.tecnologia.sistema.geral.model.EmpresaEntity;
import br.com.tecnologia.sistema.geral.repository.EmpresaEmailRepository;
import br.com.tecnologia.sistema.pessoa.model.EmailEntity;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.Optional;

@Service
public class EmpresaEmailService {

    @Autowired
    private EmpresaEmailRepository dao;

    public EmpresaEmailEntity salvarEmpresaEmail(EmailEntity email, EmpresaEntity empresa) {
        Objects.requireNonNull(email, "Email não pode ser null");
        Objects.requireNonNull(empresa, "Empresa não pode ser null");
        try {
            EmpresaEmailEntity empresaEmail = Optional.ofNullable(getByPorEmpCodigo(empresa.getEmpCodigo()))
                                                      .orElseGet(EmpresaEmailEntity::new);
            empresaEmail.setEmpresa(empresa);
            empresaEmail.setEmail(email);
            return dao.save(empresaEmail);
        } catch (Exception e) {
            throw new IllegalArgumentException("Erro ao alvar empresa email");
        }
    }

    public EmpresaEmailEntity getByPorEmpCodigo(Long empCodigo) {
        return dao.getByPorEmpCodigo(empCodigo);
    }

    @Transactional
    public void delete(Long empCodigo) {
        Optional.ofNullable(getByPorEmpCodigo(empCodigo))
                .ifPresentOrElse(
                        dao::delete,
                        () -> {
                            throw new IllegalArgumentException("Erro ao deletar o empresa e-mail");
                        }
                );
    }
}
