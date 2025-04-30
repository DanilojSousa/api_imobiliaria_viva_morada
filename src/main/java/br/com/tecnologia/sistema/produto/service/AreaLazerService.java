package br.com.tecnologia.sistema.produto.service;

import br.com.tecnologia.sistema.produto.dto.AreaLazerDTO;
import br.com.tecnologia.sistema.produto.dto.PaginacaoDTO;
import br.com.tecnologia.sistema.produto.dto.ProximidadeDTO;
import br.com.tecnologia.sistema.produto.model.AreaLazerEntity;
import br.com.tecnologia.sistema.produto.repository.AreaLazerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AreaLazerService {

    @Autowired
    private AreaLazerRepository dao;

    public List<AreaLazerDTO> getAllPorImvCodigo(Long imvCodigo){
        return dao.getAllPorImvCodigo(imvCodigo);
    }
    public AreaLazerDTO salvarDTO(AreaLazerDTO areaLazerDTO){
        return new AreaLazerDTO(salvar(areaLazerDTO));
    }

    public AreaLazerEntity salvar(AreaLazerDTO areaLazerDTO){
        AreaLazerEntity al = new AreaLazerEntity();
        if(areaLazerDTO.getArlCodigo() != null){
            al.setArlCodigo(areaLazerDTO.getArlCodigo());
        }
        al.setArlDescricao(areaLazerDTO.getArlDescricao());
        return dao.save(al);
    }

    public List<AreaLazerDTO> getAll() {
        return dao.getAll();
    }

    public Page<AreaLazerDTO> getAllPaginado(PaginacaoDTO paginacao) {
        Pageable pageable = PageRequest.of(paginacao.getPage(), paginacao.getSize());
        return dao.getAllPaginado(pageable);
    }

    public void delete(Long arlCodigo) {
        dao.delete(getById(arlCodigo));
    }

    public AreaLazerEntity getById(Long arlCodigo) {
        return dao.findById(arlCodigo).orElse(null);
    }

    public AreaLazerDTO getByIdDTO(Long arlCodigo) {
        return new AreaLazerDTO(getById(arlCodigo));
    }

}
