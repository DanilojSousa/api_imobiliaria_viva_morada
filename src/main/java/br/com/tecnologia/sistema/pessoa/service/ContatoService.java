package br.com.tecnologia.sistema.pessoa.service;

import br.com.tecnologia.sistema.acesso.dto.UsuarioDTO;
import br.com.tecnologia.sistema.acesso.model.UsuarioContatoEntity;
import br.com.tecnologia.sistema.acesso.model.UsuarioEntity;
import br.com.tecnologia.sistema.acesso.service.UsuarioContatoService;
import br.com.tecnologia.sistema.geral.model.EmpresaEmailEntity;
import br.com.tecnologia.sistema.geral.model.EmpresaEntity;
import br.com.tecnologia.sistema.geral.service.EmpresaContatoService;
import br.com.tecnologia.sistema.pessoa.dto.ContatoDTO;
import br.com.tecnologia.sistema.pessoa.model.ContatoEntity;
import br.com.tecnologia.sistema.pessoa.model.EmailEntity;
import br.com.tecnologia.sistema.pessoa.repository.ContatoRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ContatoService {

    @Autowired
    private ContatoRepository dao;
    @Autowired
    private UsuarioContatoService usuarioContatoService;

    @Autowired
    private EmpresaContatoService empresaContatoService;
    public ContatoEntity salvar(ContatoDTO contato){
        ContatoEntity cont = new ContatoEntity();
        if(contato.getCntCodigo() != null){
            cont.setCntCodigo(contato.getCntCodigo());
        }
        cont.setCntWhatsapp(contato.getCntWhatsapp());
        cont.setCntTelefone(contato.getCntTelefone());
        cont.setCntPrincipal(true);
        return dao.save(cont);
    }

    public ContatoEntity getPrincipalPorEmpCodigo(Long empCodigo){
        return dao.getPrincipalPorEmpCodigo(empCodigo)
                        .orElseThrow(() -> new IllegalStateException("Contato principal não encontrado"));
    }
    public ContatoDTO getByUsrCodigo(Long usrCodigo){
        return new ContatoDTO(dao.getByUsrCodigo(usrCodigo));
    }

    public ContatoEntity getById(Long cntCodigo) {
        return dao.findById(cntCodigo).orElse(null);
    }

    public void salvarContato(ContatoDTO contatoDTO, UsuarioEntity user) {
        ContatoEntity contato = salvar(contatoDTO);
        usuarioContatoService.salvarUsuarioContato(contato, user);
    }

    @Transactional
    public void delete(Long usrCodigo) {
        ContatoDTO contato = getByUsrCodigo(usrCodigo);
        if(contato != null){
            dao.delete(getById(contato.getCntCodigo()));
            usuarioContatoService.delete(usrCodigo);
        }
    }

    public ContatoEntity salvarContatoEmpresa(ContatoDTO contatoDTO, EmpresaEntity empresa) {
        ContatoEntity contato = salvar(contatoDTO);
        empresaContatoService.salvarEmpresaContato(contato, empresa);
        return contato;
    }

    @Transactional
    public void deleteEmpresa(Long empCodigo) {
        ContatoEntity contato = getByIdPorEmpCodigo(empCodigo);
        if(contato != null){
            dao.delete(contato);
            empresaContatoService.delete(empCodigo);
        }
    }

    public ContatoEntity getByIdPorEmpCodigo(Long empCodigo) {
        return dao.getByIdPorEmpCodigo(empCodigo);
    }
}
