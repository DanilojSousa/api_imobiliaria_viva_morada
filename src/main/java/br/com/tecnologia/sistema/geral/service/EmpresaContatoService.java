package br.com.tecnologia.sistema.geral.service;

import br.com.tecnologia.sistema.acesso.model.UsuarioContatoEntity;
import br.com.tecnologia.sistema.geral.model.EmpresaContatoEntity;
import br.com.tecnologia.sistema.geral.model.EmpresaEntity;
import br.com.tecnologia.sistema.geral.repository.EmpresaContatoRepository;
import br.com.tecnologia.sistema.pessoa.model.ContatoEntity;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.Optional;

@Service
public class EmpresaContatoService {

    @Autowired
    private EmpresaContatoRepository dao;
    public EmpresaContatoEntity salvarEmpresaContato(ContatoEntity contato, EmpresaEntity empresa) {
        Objects.requireNonNull(contato, "O contato não pode ser null");
        Objects.requireNonNull(empresa, "Empresa não pode ser null");
        try {
            EmpresaContatoEntity empresaContato = Optional.ofNullable(getByPorUsrCodigo(empresa.getEmpCodigo()))
                    .orElseGet(EmpresaContatoEntity::new);
            empresaContato.setEmpresa(empresa);
            empresaContato.setContato(contato);
            return dao.save(empresaContato);
        } catch (Exception e) {
            throw new IllegalArgumentException("Erro ao alvar empresa contato");
        }
    }

    private EmpresaContatoEntity getByPorUsrCodigo(Long empCodigo) {
        return dao.getByPorUsrCodigo(empCodigo);
    }

    @Transactional
    public void delete(Long empCodigo) {
        Optional.ofNullable(getByPorUsrCodigo(empCodigo))
                .ifPresentOrElse(
                        dao::delete,
                        () -> {
                            throw new IllegalArgumentException("Erro ao deletar o empresa contato");
                        }
                );
    }
}
