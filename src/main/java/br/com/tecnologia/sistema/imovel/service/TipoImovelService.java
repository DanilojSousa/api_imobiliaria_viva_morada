package br.com.tecnologia.sistema.imovel.service;

import br.com.tecnologia.sistema.imovel.dto.PaginacaoDTO;
import br.com.tecnologia.sistema.imovel.dto.TipoImovelDTO;
import br.com.tecnologia.sistema.imovel.model.TipoImovelEntity;
import br.com.tecnologia.sistema.imovel.repository.TipoImovelRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TipoImovelService {

    @Autowired
    private TipoImovelRepository dao;
    @Autowired
    private ModelMapper modelMapper;

    public TipoImovelEntity getById(Long tpiCodigo){
       return dao.findById(tpiCodigo)
                 .orElseThrow(() -> new IllegalArgumentException("Tipo imóvel não foi encontrado"));
    }
    public List<TipoImovelDTO> getAll(){
        return dao.getAll();
    }

    public TipoImovelDTO salvar(TipoImovelDTO tipoImovel){
        try {
            TipoImovelEntity ti = modelMapper.map(tipoImovel, TipoImovelEntity.class);
            return new TipoImovelDTO(dao.save(ti));
        } catch (Exception e) {
            throw new IllegalArgumentException("Erro ao salvar tipo imovel");
        }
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
        Optional.ofNullable(getById(tpiCodigo))
                .ifPresentOrElse(
                        dao::delete,
                        () ->{
                            throw new IllegalArgumentException("Erro ao deletar a tipo Imóvel");
                        }
                );
    }
}
