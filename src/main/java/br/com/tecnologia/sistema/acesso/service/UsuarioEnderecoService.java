package br.com.tecnologia.sistema.acesso.service;

import br.com.tecnologia.sistema.acesso.model.UsuarioEnderecoEntity;
import br.com.tecnologia.sistema.acesso.model.UsuarioEntity;
import br.com.tecnologia.sistema.acesso.repository.UsuarioEnderecoRepository;
import br.com.tecnologia.sistema.pessoa.dto.EnderecoDTO;
import br.com.tecnologia.sistema.pessoa.model.EnderecoEntity;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.Optional;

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
        return dao.findById(useCodigo)
                  .orElseThrow(() -> new IllegalArgumentException("Usuario endereço não encontrado"));
    }

    public void salvarEndereco(EnderecoEntity endereco, UsuarioEntity user) {
        Objects.requireNonNull(endereco, "Endereço não pode ser null");
        Objects.requireNonNull(user, "Usuário não pode ser null");
        try {
            UsuarioEnderecoEntity userEnd = Optional.ofNullable(getByPorUsrCodigo(user.getUsrCodigo()))
                                                    .orElseGet(UsuarioEnderecoEntity::new);
            userEnd.setEndereco(endereco);
            userEnd.setUsuario(user);
            salva(userEnd);
        } catch (Exception e) {
            throw new IllegalArgumentException("Erro ao salvar o usuario endereço");
        }
    }

    public void deleteUsrCodigo(Long usrCodigo) {
        Optional.ofNullable(getByPorUsrCodigo(usrCodigo))
                .ifPresentOrElse(
                        dao::delete,
                        () -> {
                            throw new IllegalArgumentException("Erro ao deletar o endereço");
                        }
                );
    }
}
