package br.com.tecnologia.sistema.geral.service;

import br.com.tecnologia.sistema.acesso.model.UsuarioEmailEntity;
import br.com.tecnologia.sistema.geral.model.EmpresaEntity;
import br.com.tecnologia.sistema.geral.model.EmpresaRedeSocialEntity;
import br.com.tecnologia.sistema.geral.repository.EmpresaRedeSocialRepository;
import br.com.tecnologia.sistema.pessoa.model.RedeSocialEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmpresaRedeSocialService {

    @Autowired
    private EmpresaRedeSocialRepository dao;

    public EmpresaRedeSocialEntity salvarEmpresaRedeSocial(RedeSocialEntity redeSocial, EmpresaEntity empresa) {
        EmpresaRedeSocialEntity empresaRedeSocial = getByPorEmpCodigo(empresa.getEmpCodigo());
        if(empresaRedeSocial == null){
            empresaRedeSocial = new EmpresaRedeSocialEntity();
        }
        empresaRedeSocial.setEmpresa(empresa);
        empresaRedeSocial.setRedeSocial(redeSocial);
        dao.save(empresaRedeSocial);
        return empresaRedeSocial;
    }

    private EmpresaRedeSocialEntity getByPorEmpCodigo(Long empCodigo) {
        return dao.getByPorEmpCodigo(empCodigo);
    }

    public void delete(Long empCodigo) {
        EmpresaRedeSocialEntity empresaRedeSocial = getByPorEmpCodigo(empCodigo);
        if(empresaRedeSocial != null){
            dao.delete(empresaRedeSocial);
        }
    }
}
