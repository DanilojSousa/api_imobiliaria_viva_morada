package br.com.tecnologia.sistema.acesso.service;

import br.com.tecnologia.sistema.acesso.model.UsuarioContatoEntity;
import br.com.tecnologia.sistema.acesso.model.UsuarioEntity;
import br.com.tecnologia.sistema.acesso.repository.UsuarioContatoRepository;
import br.com.tecnologia.sistema.pessoa.model.ContatoEntity;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.Optional;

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
        Objects.requireNonNull(user, "Usuário não pode ser null");
        Objects.requireNonNull(contato, "Contato não pode ser null");
        try {
            UsuarioContatoEntity usuarioContato = Optional.ofNullable(getByPorUsrCodigo(user.getUsrCodigo()))
                    .orElseGet(UsuarioContatoEntity::new);
            usuarioContato.setUsuario(user);
            usuarioContato.setContato(contato);
            salva(usuarioContato);
        } catch (Exception e) {
            throw new IllegalArgumentException("Erro ao salvar o usuario contato");
        }
    }

    @Transactional
    public void delete(Long usrCodigo) {
        Optional.ofNullable(getByPorUsrCodigo(usrCodigo))
                .ifPresentOrElse(
                        dao::delete,
                        () -> {
                            throw new IllegalArgumentException("Erro ao deletar o contato");
                        }
                );
    }
}
