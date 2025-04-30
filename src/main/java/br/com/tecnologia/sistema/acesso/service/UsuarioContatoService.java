package br.com.tecnologia.sistema.acesso.service;

import br.com.tecnologia.sistema.acesso.model.UsuarioContatoEntity;
import br.com.tecnologia.sistema.acesso.model.UsuarioEntity;
import br.com.tecnologia.sistema.acesso.repository.UsuarioContatoRepository;
import br.com.tecnologia.sistema.pessoa.model.ContatoEntity;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UsuarioContatoService {

    @Autowired
    private UsuarioContatoRepository dao;

    public UsuarioContatoEntity salva(UsuarioContatoEntity usuarioContato){
        return dao.save(usuarioContato);
    }

    public UsuarioContatoEntity getByPorUsrCodigo(Long usrCodigo) {
        return dao.getByPorUsrCodigo(usrCodigo);
    }

    public void salvarUsuarioContato(ContatoEntity contato, UsuarioEntity user) {
        UsuarioContatoEntity usuarioContato = getByPorUsrCodigo(user.getUsrCodigo());
        if(usuarioContato == null){
            usuarioContato = new UsuarioContatoEntity();
        }
        usuarioContato.setUsuario(user);
        usuarioContato.setContato(contato);
        salva(usuarioContato);
    }

    @Transactional
    public void delete(Long usrCodigo) {
        UsuarioContatoEntity usuarioContato = getByPorUsrCodigo(usrCodigo);
        if(usuarioContato != null) {
            dao.delete(usuarioContato);
        }
    }
}
