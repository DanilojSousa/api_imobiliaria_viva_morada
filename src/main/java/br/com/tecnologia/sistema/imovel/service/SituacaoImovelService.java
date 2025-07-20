package br.com.tecnologia.sistema.imovel.service;

import br.com.tecnologia.sistema.imovel.dto.PaginacaoDTO;
import br.com.tecnologia.sistema.imovel.dto.SituacaoImovelDTO;
import br.com.tecnologia.sistema.imovel.model.SituacaoImovelEntity;
import br.com.tecnologia.sistema.imovel.repository.SituacaoImovelRepository;
import org.modelmapper.ModelMapper;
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
        ModelMapper modelMapper = new ModelMapper();
        SituacaoImovelEntity si = modelMapper.map(situacaoImovel, SituacaoImovelEntity.class);
        return new SituacaoImovelDTO(dao.save(si));
    }
}
