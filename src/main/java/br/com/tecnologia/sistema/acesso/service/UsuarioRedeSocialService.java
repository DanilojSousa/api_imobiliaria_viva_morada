package br.com.tecnologia.sistema.acesso.service;

import br.com.tecnologia.sistema.acesso.model.UsuarioEntity;
import br.com.tecnologia.sistema.acesso.model.UsuarioRedeSocialEntity;
import br.com.tecnologia.sistema.acesso.repository.UsuarioRedeSocialRepository;
import br.com.tecnologia.sistema.pessoa.model.RedeSocialEntity;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UsuarioRedeSocialService {

    @Autowired
    private UsuarioRedeSocialRepository dao;

    public UsuarioRedeSocialEntity salva(UsuarioRedeSocialEntity usuarioRedeSocial){
        return dao.save(usuarioRedeSocial);
    }

    public UsuarioRedeSocialEntity getByPorUsrCodigo(Long usrCodigo) {
        return dao.getByPorUsrCodigo(usrCodigo);
    }

    public void salvarUsuarioredeSocial(RedeSocialEntity redeSocial, UsuarioEntity user) {
        UsuarioRedeSocialEntity usuarioRedeSocial = getByPorUsrCodigo(user.getUsrCodigo());
        if(usuarioRedeSocial == null){
            usuarioRedeSocial = new UsuarioRedeSocialEntity();
        }
        usuarioRedeSocial.setUsuario(user);
        usuarioRedeSocial.setRedeSocial(redeSocial);
        salva(usuarioRedeSocial);
    }

    @Transactional
    public void delete(Long usrCodigo) {
        UsuarioRedeSocialEntity usuarioRedeSocial = getByPorUsrCodigo(usrCodigo);
        if(usuarioRedeSocial != null){
            dao.delete(usuarioRedeSocial);
        }
    }
}
