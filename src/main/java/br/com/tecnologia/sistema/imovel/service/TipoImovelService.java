package br.com.tecnologia.sistema.imovel.service;

import br.com.tecnologia.sistema.imovel.dto.PaginacaoDTO;
import br.com.tecnologia.sistema.imovel.dto.TipoImovelDTO;
import br.com.tecnologia.sistema.imovel.model.TipoImovelEntity;
import br.com.tecnologia.sistema.imovel.repository.TipoImovelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TipoImovelService {

    @Autowired
    private TipoImovelRepository dao;

    public TipoImovelEntity getById(Long tpiCodigo){
       return dao.findById(tpiCodigo).orElse(null);
    }
    public List<TipoImovelDTO> getAll(){
        return dao.getAll();
    }
    public TipoImovelDTO salvar(TipoImovelDTO tipoImovel){
        TipoImovelEntity ti = new TipoImovelEntity();
        if(tipoImovel.getTpiCodigo() != null){
            ti.setTpiCodigo(tipoImovel.getTpiCodigo());
        }
        ti.setTpiDescricao(tipoImovel.getTpiDescricao());
        return new TipoImovelDTO(dao.save(ti));
    }

    public List<TipoImovelDTO> getAllPorImovelAtivo() {
        return dao.getAllPorImovelAtivo();
    }

    public TipoImovelDTO getByIdDTO(Long tpiCodigo) {
        return new TipoImovelDTO(getById(tpiCodigo));
    }

    public Page<TipoImovelDTO> getAllPaginado(PaginacaoDTO paginacao) {
        Pageable pageable = PageRequest.of(paginacao.getPage(), paginacao.getSize());
        return dao.getAllPaginado(pageable);
    }

    public void delete(Long tpiCodigo) {
        dao.delete(getById(tpiCodigo));
    }
}
