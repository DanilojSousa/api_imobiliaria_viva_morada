package br.com.tecnologia.sistema.geral.service;

import br.com.tecnologia.sistema.acesso.model.UsuarioEnderecoEntity;
import br.com.tecnologia.sistema.geral.model.EmpresaEnderecoEntity;
import br.com.tecnologia.sistema.geral.model.EmpresaEntity;
import br.com.tecnologia.sistema.geral.repository.EmpresaEnderecoRepository;
import br.com.tecnologia.sistema.pessoa.model.EnderecoEntity;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmpresaEnderecoService {

    @Autowired
    private EmpresaEnderecoRepository dao;

    public EmpresaEnderecoEntity salvarEnderecoEmpresa(EnderecoEntity endereco, EmpresaEntity empresa) {
        EmpresaEnderecoEntity empEnd = getByPorUsrCodigo(empresa.getEmpCodigo());
        if(empEnd == null){
            empEnd = new EmpresaEnderecoEntity();
        }
        empEnd.setEndereco(endereco);
        empEnd.setEmpresa(empresa);
        return dao.save(empEnd);
    }

    private EmpresaEnderecoEntity getByPorUsrCodigo(Long empCodigo) {
        return dao.getByPorUsrCodigo(empCodigo);
    }

    @Transactional
    public void deleteEmpresa(Long empCodigo) {
        EmpresaEnderecoEntity empEnd = getByPorUsrCodigo(empCodigo);
        if(empEnd != null){
            dao.delete(empEnd);
        }
    }
}
