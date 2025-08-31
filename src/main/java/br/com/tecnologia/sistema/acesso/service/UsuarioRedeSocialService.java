package br.com.tecnologia.sistema.acesso.service;

import br.com.tecnologia.sistema.acesso.model.UsuarioEntity;
import br.com.tecnologia.sistema.acesso.model.UsuarioRedeSocialEntity;
import br.com.tecnologia.sistema.acesso.repository.UsuarioRedeSocialRepository;
import br.com.tecnologia.sistema.pessoa.model.RedeSocialEntity;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.Optional;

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

    public void salvarUsuarioRedeSocial(RedeSocialEntity redeSocial, UsuarioEntity user) {
        Objects.requireNonNull(redeSocial, "A rede Social não pode ser null");
        Objects.requireNonNull(user, "O Usuário não pode ser null");
        try {
            UsuarioRedeSocialEntity usuarioRedeSocial = Optional.ofNullable(getByPorUsrCodigo(user.getUsrCodigo()))
                                                                .orElseGet(UsuarioRedeSocialEntity::new);
            usuarioRedeSocial.setUsuario(user);
            usuarioRedeSocial.setRedeSocial(redeSocial);
            salva(usuarioRedeSocial);
        } catch (Exception e) {
            throw new IllegalArgumentException("Erro ao salvar o usuario rede social");
        }
    }

    @Transactional
    public void delete(Long usrCodigo) {
        Optional.ofNullable(getByPorUsrCodigo(usrCodigo))
                .ifPresentOrElse(
                        dao::delete,
                        () -> {
                            throw new IllegalArgumentException("Erro ao deletar a ede social");
                        }
                );
    }
}
