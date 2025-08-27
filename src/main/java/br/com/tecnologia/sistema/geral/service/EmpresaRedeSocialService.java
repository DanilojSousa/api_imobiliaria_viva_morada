package br.com.tecnologia.sistema.geral.service;

import br.com.tecnologia.sistema.acesso.model.UsuarioEmailEntity;
import br.com.tecnologia.sistema.geral.model.EmpresaEntity;
import br.com.tecnologia.sistema.geral.model.EmpresaRedeSocialEntity;
import br.com.tecnologia.sistema.geral.repository.EmpresaRedeSocialRepository;
import br.com.tecnologia.sistema.pessoa.model.RedeSocialEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.Optional;

@Service
public class EmpresaRedeSocialService {

    @Autowired
    private EmpresaRedeSocialRepository dao;

    public EmpresaRedeSocialEntity salvarEmpresaRedeSocial(RedeSocialEntity redeSocial, EmpresaEntity empresa) {
        Objects.requireNonNull(redeSocial, "Rede social não pode ser null");
        Objects.requireNonNull(empresa, "Empresa não pode ser null");
        try {
            EmpresaRedeSocialEntity empresaRedeSocial = Optional.ofNullable(getByPorEmpCodigo(empresa.getEmpCodigo()))
                                                                .orElseGet(EmpresaRedeSocialEntity::new);
            empresaRedeSocial.setEmpresa(empresa);
            empresaRedeSocial.setRedeSocial(redeSocial);
            return dao.save(empresaRedeSocial);
        } catch (Exception e) {
            throw new IllegalArgumentException("Erro ao salvar empresa rede social");
        }
    }

    private EmpresaRedeSocialEntity getByPorEmpCodigo(Long empCodigo) {
        return dao.getByPorEmpCodigo(empCodigo);
    }

    public void delete(Long empCodigo) {
        Optional.ofNullable(getByPorEmpCodigo(empCodigo))
                .ifPresentOrElse(
                        dao::delete,
                        () -> {
                            throw  new IllegalArgumentException("Erro ao deletar empresa rede social");
                        }
                );
    }
}
