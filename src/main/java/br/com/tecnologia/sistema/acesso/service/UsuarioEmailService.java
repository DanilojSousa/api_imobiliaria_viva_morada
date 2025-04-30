package br.com.tecnologia.sistema.acesso.service;

import br.com.tecnologia.sistema.acesso.model.UsuarioEmailEntity;
import br.com.tecnologia.sistema.acesso.model.UsuarioEntity;
import br.com.tecnologia.sistema.acesso.repository.UsuarioEmailRepository;
import br.com.tecnologia.sistema.geral.model.EmpresaEmailEntity;
import br.com.tecnologia.sistema.geral.model.EmpresaEntity;
import br.com.tecnologia.sistema.pessoa.model.EmailEntity;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UsuarioEmailService {

    @Autowired
    private UsuarioEmailRepository dao;

    public UsuarioEmailEntity salva(UsuarioEmailEntity usuarioEmail){
        return dao.save(usuarioEmail);
    }

    public UsuarioEmailEntity getByPorEmaEmail(String emaEmail){
        return dao.getByPorEmaEmail(emaEmail);
    }

    public UsuarioEmailEntity getByPorUsrCodigo(Long usrCodigo) {
        return dao.getByPorUsrCodigo(usrCodigo);
    }

    public void salvarUsuarioEmail(EmailEntity email, UsuarioEntity user) {
        UsuarioEmailEntity usuarioEmail = getByPorUsrCodigo(user.getUsrCodigo());
        if(usuarioEmail == null){
            usuarioEmail = new UsuarioEmailEntity();
        }
        usuarioEmail.setUsuario(user);
        usuarioEmail.setEmail(email);
        salva(usuarioEmail);
    }

    @Transactional
    public void delete(Long  usrCodigo) {
        UsuarioEmailEntity usuarioEmail = getByPorUsrCodigo(usrCodigo);
        if(usuarioEmail != null) {
            dao.delete(usuarioEmail);
        }
    }


}
