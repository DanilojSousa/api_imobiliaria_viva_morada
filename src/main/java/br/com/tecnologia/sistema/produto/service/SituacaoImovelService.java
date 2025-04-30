package br.com.tecnologia.sistema.produto.service;

import br.com.tecnologia.sistema.produto.dto.PaginacaoDTO;
import br.com.tecnologia.sistema.produto.dto.SituacaoImovelDTO;
import br.com.tecnologia.sistema.produto.model.SituacaoImovelEntity;
import br.com.tecnologia.sistema.produto.repository.SituacaoImovelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SituacaoImovelService {

    @Autowired
    private SituacaoImovelRepository dao;

    public SituacaoImovelEntity getById(Long stiCodigo){
        return dao.findById(stiCodigo).orElse(null);
    }

    public SituacaoImovelDTO getByIdDTO(Long stiCodigo) {
        return new SituacaoImovelDTO(getById(stiCodigo));
    }

    public Page<SituacaoImovelDTO> getAllPaginado(PaginacaoDTO paginacao) {
        Pageable pageable = PageRequest.of(paginacao.getPage(), paginacao.getSize());
        return dao.getAllPaginado(pageable);
    }

    public void delete(Long stiCodigo) {
        dao.delete(getById(stiCodigo));
    }

    public List<SituacaoImovelDTO> getAll() {
        return dao.getAll();
    }

    public SituacaoImovelDTO salvar(SituacaoImovelDTO situacaoImovel) {
        SituacaoImovelEntity si = new SituacaoImovelEntity();
        if(situacaoImovel.getStiCodigo() != null){
            si.setStiCodigo(situacaoImovel.getStiCodigo());
        }
        si.setStiDescricao(situacaoImovel.getStiDescricao());
        return new SituacaoImovelDTO(dao.save(si));
    }
}
