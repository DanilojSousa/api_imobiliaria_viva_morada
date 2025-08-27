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
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ContatoService {

    @Autowired
    private ContatoRepository dao;
    @Autowired
    private UsuarioContatoService usuarioContatoService;
    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private EmpresaContatoService empresaContatoService;

    public ContatoEntity salvar(ContatoDTO contato){
        try {
            ContatoEntity cont = modelMapper.map(contato, ContatoEntity.class);
            cont.setCntPrincipal(true);
            return dao.save(cont);
        } catch (Exception e) {
            throw new IllegalArgumentException("Erro ao salvar contato");
        }
    }

    public ContatoEntity getPrincipalPorEmpCodigo(Long empCodigo){
        return dao.getPrincipalPorEmpCodigo(empCodigo)
                        .orElseThrow(() -> new IllegalArgumentException("Contato principal não encontrado"));
    }
    public ContatoDTO getByUsrCodigo(Long usrCodigo){
        return new ContatoDTO(dao.getByUsrCodigo(usrCodigo));
    }

    public ContatoEntity getById(Long cntCodigo) {
        return dao.findById(cntCodigo).orElse(null);
    }

    public void salvarContato(ContatoDTO contatoDTO, UsuarioEntity user) {
        try{
            Optional.ofNullable(contatoDTO)
                    .map(this::salvar)
                    .ifPresent(c -> usuarioContatoService.salvarUsuarioContato(c, user));
        } catch (Exception e) {
            throw new IllegalArgumentException("Erro ao salvar contato usuário");
        }
    }

    @Transactional
    public void delete(Long usrCodigo) {
        try{
            Optional.ofNullable(getByUsrCodigo(usrCodigo))
                    .ifPresent(contato -> {
                        dao.deleteById(contato.getCntCodigo());
                        usuarioContatoService.delete(usrCodigo);
                    });
        } catch (Exception e) {
            throw new IllegalArgumentException("Erro ao deletar contato usuário");
        }
    }

    public ContatoEntity salvarContatoEmpresa(ContatoDTO contatoDTO, EmpresaEntity empresa) {
        try{
            return Optional.ofNullable(contatoDTO)
                    .map(this::salvar)
                    .map(c -> {
                        empresaContatoService.salvarEmpresaContato(c, empresa);
                        return c;
                    })
                    .orElse(null);
        } catch (Exception e) {
            throw new IllegalArgumentException("Erro ao salvar contato empresa");
        }
    }

    @Transactional
    public void deleteEmpresa(Long empCodigo) {
        try{
            Optional.ofNullable(getByIdPorEmpCodigo(empCodigo))
                    .ifPresent(contato -> {
                        dao.delete(contato);;
                        empresaContatoService.delete(empCodigo);
                    });
        } catch (Exception e) {
            throw new IllegalArgumentException("Erro ao deletar contato empresa");
        }
    }

    public ContatoEntity getByIdPorEmpCodigo(Long empCodigo) {
        return dao.getByIdPorEmpCodigo(empCodigo);
    }
}
