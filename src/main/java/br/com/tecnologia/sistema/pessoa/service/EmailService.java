package br.com.tecnologia.sistema.pessoa.service;

import br.com.tecnologia.sistema.acesso.dto.UsuarioDTO;
import br.com.tecnologia.sistema.acesso.model.UsuarioEmailEntity;
import br.com.tecnologia.sistema.acesso.model.UsuarioEntity;
import br.com.tecnologia.sistema.acesso.service.UsuarioEmailService;
import br.com.tecnologia.sistema.geral.model.EmpresaEmailEntity;
import br.com.tecnologia.sistema.geral.model.EmpresaEntity;
import br.com.tecnologia.sistema.geral.service.EmpresaEmailService;
import br.com.tecnologia.sistema.pessoa.dto.EmailDTO;
import br.com.tecnologia.sistema.pessoa.model.EmailEntity;
import br.com.tecnologia.sistema.pessoa.model.RedeSocialEntity;
import br.com.tecnologia.sistema.pessoa.repository.EmailRepository;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class EmailService {

    @Autowired
    private EmailRepository dao;

    @Autowired
    private UsuarioEmailService usuarioEmailService;
    @Autowired
    private EmpresaEmailService empresaEmailService;
    @Autowired
    private ModelMapper modelMapper;

    public EmailEntity salvar(EmailDTO email){
        try{
            EmailEntity e = modelMapper.map(email, EmailEntity.class);
            return dao.save(e);
        } catch (Exception e) {
            throw new IllegalArgumentException("Erro ao salvar e-mail");
        }
    }

    public EmailEntity getPrincipalPorEmpCodigo(Long empCodigo){
        return dao.getPrincipalPorEmpCodigo(empCodigo)
                  .orElseThrow(() -> new IllegalArgumentException("Email principal não encontrado"));
    }
    public EmailEntity getPrincipalPorUsrCodigo(Long usrCodigo){
        return dao.getPrincipalPorUsrCodigo(usrCodigo)
                  .orElseThrow(() -> new IllegalArgumentException("Email principal não encontrado"));
    }

    public EmailEntity findByEmaEmail(String emaEmail) {
        return dao.findByEmaEmail(emaEmail);
    }

    public void salvarEmail(EmailDTO emailDTO, UsuarioEntity user) {
        try {
            Optional.ofNullable(emailDTO)
                    .map(this::salvar)
                    .ifPresent(e -> usuarioEmailService.salvarUsuarioEmail(e, user));
        }catch (Exception e){
            throw new IllegalArgumentException("Erro ao salvar o email usuário");
        }
    }

    @Transactional
    public void delete(Long usrCodigo) {
        try {
            Optional.ofNullable(getByIdPorUsrCodigo(usrCodigo))
                    .ifPresent( email -> {
                        dao.delete(email);
                        usuarioEmailService.delete(usrCodigo);
                    });
        } catch (Exception e) {
            throw new IllegalArgumentException("Erro ao deletar email usuário");
        }
    }

    public EmailEntity getByIdPorUsrCodigo(Long usrCodigo) {
        return dao.getByIdPorUsrCodigo(usrCodigo);
    }

    public EmailEntity salvarEmailEmpresa(EmailDTO emailDTO, EmpresaEntity empresa) {
        try {
            Optional.ofNullable(emailDTO)
                    .map(this::salvar)
                    .map(email -> {
                        empresaEmailService.salvarEmpresaEmail(email, empresa);
                        return email;
                    });
        } catch (Exception e) {
            throw new IllegalArgumentException("Erro ao salvar email empresa");
        }
        return null;
    }

    @Transactional
    public void deleteEmpresa(Long empCodigo) {
        try {
            Optional.ofNullable(getByIdPorEmpCodigo(empCodigo))
                    .ifPresent( email -> {
                        dao.delete(email);
                        empresaEmailService.delete(empCodigo);
                    });
        } catch (Exception e) {
            throw new IllegalArgumentException("Erro ao deletar email empresa");
        }
    }

    private EmailEntity getByIdPorEmpCodigo(Long empCodigo) {
        return dao.getByIdPorEmpCodigo(empCodigo);
    }
}
