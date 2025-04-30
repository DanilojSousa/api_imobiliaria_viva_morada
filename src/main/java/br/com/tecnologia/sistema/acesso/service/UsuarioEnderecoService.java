package br.com.tecnologia.sistema.acesso.service;

import br.com.tecnologia.sistema.acesso.model.UsuarioEnderecoEntity;
import br.com.tecnologia.sistema.acesso.model.UsuarioEntity;
import br.com.tecnologia.sistema.acesso.repository.UsuarioEnderecoRepository;
import br.com.tecnologia.sistema.pessoa.dto.EnderecoDTO;
import br.com.tecnologia.sistema.pessoa.model.EnderecoEntity;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UsuarioEnderecoService {

    @Autowired
    private UsuarioEnderecoRepository dao;

    public UsuarioEnderecoEntity salva(UsuarioEnderecoEntity usuarioEndereco){
        return dao.save(usuarioEndereco);
    }

    public UsuarioEnderecoEntity getByPorUsrCodigo(Long usrCodigo) {
        return dao.getByPorUsrCodigo(usrCodigo);
    }
    @Transactional
    public void delete(UsuarioEnderecoEntity usuarioEndereco){
        dao.delete(usuarioEndereco);
    }
    public UsuarioEnderecoEntity getById(Long useCodigo){
        return dao.findById(useCodigo).orElse(null);
    }

    public void salvarEndereco(EnderecoEntity endereco, UsuarioEntity user) {
        UsuarioEnderecoEntity userEnd = getByPorUsrCodigo(user.getUsrCodigo());
        if(userEnd == null){
            userEnd = new UsuarioEnderecoEntity();
        }
        userEnd.setEndereco(endereco);
        userEnd.setUsuario(user);
        salva(userEnd);
    }

    public void deleteUsrCodigo(Long usrCodigo) {
        UsuarioEnderecoEntity ue = getByPorUsrCodigo(usrCodigo);
        if(ue != null){
            delete(ue);
        }
    }
}
