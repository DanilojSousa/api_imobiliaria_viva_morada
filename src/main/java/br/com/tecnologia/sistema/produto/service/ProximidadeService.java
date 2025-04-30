package br.com.tecnologia.sistema.produto.service;

import br.com.tecnologia.sistema.produto.dto.AreaLazerDTO;
import br.com.tecnologia.sistema.produto.dto.PaginacaoDTO;
import br.com.tecnologia.sistema.produto.dto.ProximidadeDTO;
import br.com.tecnologia.sistema.produto.model.AreaLazerEntity;
import br.com.tecnologia.sistema.produto.model.ProximidadeEntity;
import br.com.tecnologia.sistema.produto.repository.AreaLazerRepository;
import br.com.tecnologia.sistema.produto.repository.ProximidadeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProximidadeService {

    @Autowired
    private ProximidadeRepository dao;

    public List<ProximidadeDTO> getAllPorImvCodigo(Long imvCodigo){
        return dao.getAllPorImvCodigo(imvCodigo);
    }
    public ProximidadeDTO salvarDTO(ProximidadeDTO proximidade){
        return new ProximidadeDTO(salvar(proximidade));
    }
    public ProximidadeEntity salvar(ProximidadeDTO proximidadeDTO){
        ProximidadeEntity prox = new ProximidadeEntity();
        if(proximidadeDTO.getPrxCodigo() != null){
            prox.setPrxCodigo(proximidadeDTO.getPrxCodigo());
        }
        prox.setPrxDescricao(proximidadeDTO.getPrxDescricao());
        return dao.save(prox);
    }

    public List<ProximidadeDTO> getAll() {
        return dao.getAll();
    }

    public Page<ProximidadeDTO> getAllPaginado(PaginacaoDTO paginacao) {
        Pageable pageable = PageRequest.of(paginacao.getPage(), paginacao.getSize());
        return dao.getAllPaginado(pageable);
    }

    public void delete(Long prxCodigo) {
        dao.delete(getById(prxCodigo));
    }

    public ProximidadeEntity getById(Long prxCodigo) {
        return dao.findById(prxCodigo).orElse(null);
    }

    public ProximidadeDTO getByIdDTO(Long prxCodigo) {
        return new ProximidadeDTO(getById(prxCodigo));
    }
}
