package br.com.tecnologia.sistema.geral.service;

import br.com.tecnologia.sistema.geral.model.EmpresaEmailEntity;
import br.com.tecnologia.sistema.geral.model.EmpresaEntity;
import br.com.tecnologia.sistema.geral.repository.EmpresaEmailRepository;
import br.com.tecnologia.sistema.pessoa.model.EmailEntity;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmpresaEmailService {

    @Autowired
    private EmpresaEmailRepository dao;

    public EmpresaEmailEntity salvarEmpresaEmail(EmailEntity email, EmpresaEntity empresa) {
        EmpresaEmailEntity empresaEmail = getByPorEmpCodigo(empresa.getEmpCodigo());
        if(empresaEmail == null){
            empresaEmail = new EmpresaEmailEntity();
        }
        empresaEmail.setEmpresa(empresa);
        empresaEmail.setEmail(email);
        return dao.save(empresaEmail);
    }

    public EmpresaEmailEntity getByPorEmpCodigo(Long empCodigo) {
        return dao.getByPorEmpCodigo(empCodigo);
    }

    @Transactional
    public void delete(Long empCodigo) {
        EmpresaEmailEntity empresaEmail = getByPorEmpCodigo(empCodigo);
        if(empresaEmail != null){
            dao.delete(empresaEmail);
        }
    }
}
