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
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private EmailRepository dao;

    @Autowired
    private UsuarioEmailService usuarioEmailService;

    @Autowired
    private EmpresaEmailService empresaEmailService;

    public EmailEntity salvar(EmailDTO email){
        EmailEntity e = new EmailEntity();
        if(email.getEmaCodigo() != null){
            e.setEmaCodigo(email.getEmaCodigo());
        }
        e.setEmaSenha(email.getEmaSenha());
        e.setEmaEmail(email.getEmaEmail());
        e.setEmaPrincipal(true);
        e.setEmaHost(email.getEmaHost());
        e.setEmaPort(email.getEmaPort());
        e.setEmaTlsProtocol(email.getEmaTlsProtocol());
        return dao.save(e);
    }

    public EmailEntity getPrincipalPorEmpCodigo(Long empCodigo){
        return dao.getPrincipalPorEmpCodigo(empCodigo)
                    .orElseThrow(() -> new IllegalStateException("Email principal não encontrado"));
    }
    public EmailEntity getPrincipalPorUsrCodigo(Long usrCodigo){
        return dao.getPrincipalPorUsrCodigo(usrCodigo)
                .orElseThrow(() -> new IllegalStateException("Email principal não encontrado"));
    }

    public EmailEntity findByEmaEmail(String emaEmail) {
        return dao.findByEmaEmail(emaEmail);
    }

    public void salvarEmail(EmailDTO emailDTO, UsuarioEntity user) {
        EmailEntity email = salvar(emailDTO);
        usuarioEmailService.salvarUsuarioEmail(email, user);
    }

    @Transactional
    public void delete(Long usrCodigo) {
        EmailEntity email = getByIdPorUsrCodigo(usrCodigo);
        if(email != null){
            dao.delete(email);
            usuarioEmailService.delete(usrCodigo);
        }
    }

    public EmailEntity getByIdPorUsrCodigo(Long usrCodigo) {
        return dao.getByIdPorUsrCodigo(usrCodigo);
    }

    public EmailEntity salvarEmailEmpresa(EmailDTO emailDTO, EmpresaEntity empresa) {
        EmailEntity email = salvar(emailDTO);
        empresaEmailService.salvarEmpresaEmail(email, empresa);
        return email;
    }

    @Transactional
    public void deleteEmpresa(Long empCodigo) {
        EmailEntity email = getByIdPorEmpCodigo(empCodigo);
        if(email != null){
            dao.delete(email);
            empresaEmailService.delete(empCodigo);
        }
    }

    private EmailEntity getByIdPorEmpCodigo(Long empCodigo) {
        return dao.getByIdPorEmpCodigo(empCodigo);
    }
}
