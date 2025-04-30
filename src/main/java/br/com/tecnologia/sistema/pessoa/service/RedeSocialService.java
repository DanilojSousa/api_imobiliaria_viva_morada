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
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RedeSocialService {

    @Autowired
    private RedeSocialRepository dao;
    @Autowired
    private UsuarioRedeSocialService usuarioRedeSocialService;

    @Autowired
    private EmpresaRedeSocialService empresaRedeSocialService;

    public RedeSocialEntity salvar(RedeSocialDTO redeSocial){
        RedeSocialEntity rs = new RedeSocialEntity();
        if(redeSocial.getRsoCodigo() != null){
            rs.setRsoCodigo(redeSocial.getRsoCodigo());
        }
        rs.setRsoInstagram(redeSocial.getRsoInstagram());
        return dao.save(rs);
    }

    public void salvarRedeSocial(RedeSocialDTO redeSocialDTO, UsuarioEntity user) {
		RedeSocialEntity redeSocial = salvar(redeSocialDTO);
		usuarioRedeSocialService.salvarUsuarioredeSocial(redeSocial, user);
    }

    public RedeSocialEntity getById(Long rsoCodigo){
        return dao.findById(rsoCodigo).orElse(null);
    }
    @Transactional
    public void delete(Long usrCodigo) {
        RedeSocialEntity redeSocial = getByUsrCodigo(usrCodigo);
        if(redeSocial != null){
            dao.delete(redeSocial);
            usuarioRedeSocialService.delete(usrCodigo);
        }
    }

    private RedeSocialEntity getByUsrCodigo(Long usrCodigo) {
        return dao.getByUsrCodigo(usrCodigo);
    }

    public RedeSocialEntity salvarRedeSocialEmpresa(RedeSocialDTO redeSocialDTO, EmpresaEntity empresa) {
        if(redeSocialDTO.getRsoInstagram() != null) {
            RedeSocialEntity redeSocial = salvar(redeSocialDTO);
            empresaRedeSocialService.salvarEmpresaRedeSocial(redeSocial, empresa);
            return redeSocial;
        }
        return new RedeSocialEntity();
    }

    @Transactional
    public void deleteEmpresa(Long empCodigo) {
        RedeSocialEntity redeSocial = getByIdPorEmpCodigo(empCodigo);
        if(redeSocial != null){
            dao.delete(redeSocial);
            empresaRedeSocialService.delete(empCodigo);
        }
    }

    @Transactional
    private RedeSocialEntity getByIdPorEmpCodigo(Long empCodigo) {
        return dao.getByIdPorEmpCodigo(empCodigo);
    }
}
