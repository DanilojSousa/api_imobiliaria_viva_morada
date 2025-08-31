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

import java.util.Objects;
import java.util.Optional;

@Service
public class UsuarioEmailService {

    @Autowired
    private UsuarioEmailRepository dao;

    public UsuarioEmailEntity salva(UsuarioEmailEntity usuarioEmail){
        try {
            return dao.save(usuarioEmail);
        } catch (Exception e) {
            throw new IllegalArgumentException("Usuario email não encontrado");
        }
    }

    public UsuarioEmailEntity getByPorEmaEmail(String emaEmail){
        return dao.getByPorEmaEmail(emaEmail);
    }

    public UsuarioEmailEntity getByPorUsrCodigo(Long usrCodigo) {
        return dao.getByPorUsrCodigo(usrCodigo);
    }

    public void salvarUsuarioEmail(EmailEntity email, UsuarioEntity user) {
        Objects.requireNonNull(user, "Usuário não pode ser null");
        Objects.requireNonNull(email, "Email não pode ser null");
        try {
            UsuarioEmailEntity usuarioEmail = Optional.ofNullable(getByPorUsrCodigo(user.getUsrCodigo())).orElseGet(UsuarioEmailEntity::new);

            usuarioEmail.setUsuario(user);
            usuarioEmail.setEmail(email);
            salva(usuarioEmail);
        } catch (Exception e) {
            throw new IllegalArgumentException("Erro ao salvar o usuario email");
        }
    }

    @Transactional
    public void delete(Long  usrCodigo) {
        Optional.ofNullable(getByPorUsrCodigo(usrCodigo))
                .ifPresentOrElse(
                        dao::delete,
                        () -> {
                            throw new IllegalArgumentException("Erro ao deletar o usuário e-mail");
                        }
                );
    }


}
