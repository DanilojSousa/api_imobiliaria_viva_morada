package br.com.tecnologia.sistema.pessoa.service;

import br.com.tecnologia.sistema.acesso.model.UsuarioEntity;
import br.com.tecnologia.sistema.acesso.model.UsuarioRedeSocialEntity;
import br.com.tecnologia.sistema.acesso.service.UsuarioRedeSocialService;
import br.com.tecnologia.sistema.geral.model.EmpresaEmailEntity;
import br.com.tecnologia.sistema.geral.model.EmpresaEntity;
import br.com.tecnologia.sistema.geral.service.EmpresaRedeSocialService;
import br.com.tecnologia.sistema.pessoa.dto.RedeSocialDTO;
import br.com.tecnologia.sistema.pessoa.model.EmailEntity;
import br.com.tecnologia.sistema.pessoa.model.RedeSocialEntity;
import br.com.tecnologia.sistema.pessoa.repository.RedeSocialRepository;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class RedeSocialService {

    @Autowired
    private RedeSocialRepository dao;
    @Autowired
    private UsuarioRedeSocialService usuarioRedeSocialService;
    @Autowired
    private ModelMapper modelMapper;
    @Autowired
    private EmpresaRedeSocialService empresaRedeSocialService;

    public RedeSocialEntity salvar(RedeSocialDTO redeSocial){
        try{
            RedeSocialEntity rs = modelMapper.map(redeSocial, RedeSocialEntity.class);
            return dao.save(rs);
        } catch (Exception e) {
            throw new IllegalArgumentException("Erro ao salvar rede social");
        }
    }

    public void salvarRedeSocial(RedeSocialDTO redeSocialDTO, UsuarioEntity user) {
        try {
            Optional.ofNullable(redeSocialDTO)
                    .map(this::salvar)
                    .ifPresent(rs -> usuarioRedeSocialService.salvarUsuarioRedeSocial(rs, user));
        } catch (Exception e) {
            throw new IllegalArgumentException("Erro ao salvar a Rede social usuário");
        }
    }

    public RedeSocialEntity getById(Long rsoCodigo){
        return dao.findById(rsoCodigo).orElse(null);
    }
    @Transactional

    public void delete(Long usrCodigo) {
        try {
            Optional.ofNullable(getByUsrCodigo(usrCodigo))
                    .ifPresent(rs -> {
                        dao.delete(rs);
                        usuarioRedeSocialService.delete(usrCodigo);
                    });
        } catch (Exception e) {
            throw new IllegalArgumentException("Erro ao deletar rede social usuário");
        }
    }

    private RedeSocialEntity getByUsrCodigo(Long usrCodigo) {
        return dao.getByUsrCodigo(usrCodigo);
    }

    public RedeSocialEntity salvarRedeSocialEmpresa(RedeSocialDTO redeSocialDTO, EmpresaEntity empresa) {
        try {
            Optional.ofNullable(redeSocialDTO)
                    .filter(f -> f.getRsoInstagram() != null)
                    .map(this::salvar)
                    .map(rs -> {
                        empresaRedeSocialService.salvarEmpresaRedeSocial(rs, empresa);
                        return rs;
                    });
        } catch (Exception e) {
            throw new IllegalArgumentException("Erro ao salvar rede social empresa");
        }
        return null;
    }

    @Transactional
    public void deleteEmpresa(Long empCodigo) {
        try{
            Optional.ofNullable(getByIdPorEmpCodigo(empCodigo))
                    .ifPresent(rs -> {
                        dao.delete(rs);
                        empresaRedeSocialService.delete(empCodigo);
                    });
        } catch (Exception e) {
            throw new IllegalArgumentException("Erro ao deletar rede social empresa");
        }
    }

    @Transactional
    private RedeSocialEntity getByIdPorEmpCodigo(Long empCodigo) {
        return dao.getByIdPorEmpCodigo(empCodigo);
    }
}
