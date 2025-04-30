package br.com.tecnologia.sistema.geral.service;

import br.com.tecnologia.sistema.acesso.model.UsuarioContatoEntity;
import br.com.tecnologia.sistema.geral.model.EmpresaContatoEntity;
import br.com.tecnologia.sistema.geral.model.EmpresaEntity;
import br.com.tecnologia.sistema.geral.repository.EmpresaContatoRepository;
import br.com.tecnologia.sistema.pessoa.model.ContatoEntity;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmpresaContatoService {

    @Autowired
    private EmpresaContatoRepository dao;
    public EmpresaContatoEntity salvarEmpresaContato(ContatoEntity contato, EmpresaEntity empresa) {
        EmpresaContatoEntity empresaContato = getByPorUsrCodigo(empresa.getEmpCodigo());
        if(empresaContato == null){
            empresaContato = new EmpresaContatoEntity();
        }
        empresaContato.setEmpresa(empresa);
        empresaContato.setContato(contato);
        return dao.save(empresaContato);
    }

    private EmpresaContatoEntity getByPorUsrCodigo(Long empCodigo) {
        return dao.getByPorUsrCodigo(empCodigo);
    }

    @Transactional
    public void delete(Long empCodigo) {
        EmpresaContatoEntity empresaContato = getByPorUsrCodigo(empCodigo);
        if(empresaContato != null){
            dao.delete(empresaContato);
        }
    }
}
