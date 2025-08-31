package br.com.tecnologia.sistema.imovel.service;

import br.com.tecnologia.sistema.imovel.dto.NegocioDTO;
import br.com.tecnologia.sistema.imovel.dto.PaginacaoDTO;
import br.com.tecnologia.sistema.imovel.model.LocalizacaoPraiaEntity;
import br.com.tecnologia.sistema.imovel.model.NegocioEntity;
import br.com.tecnologia.sistema.imovel.repository.NegocioRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class NegocioService {

    @Autowired
    private NegocioRepository dao;
    @Autowired
    private ModelMapper modelMapper;

    public List<NegocioDTO> getAllPorImovelAtivo(){
        return dao.getAllPorImovelAtivo();
    }
    public NegocioEntity getById(Long ngcCodigo){
        return dao.findById(ngcCodigo)
                  .orElseThrow(() -> new IllegalArgumentException("Negócio não encontrado"));
    }
    public NegocioDTO getByIdDTO(Long ngcCodigo) {
        return new NegocioDTO(getById(ngcCodigo));
    }

    public Page<NegocioDTO> getAllPaginado(PaginacaoDTO paginacao) {
        Pageable pageable = PageRequest.of(paginacao.getPage(), paginacao.getSize());
        return dao.getAllPaginado(pageable);
    }

    public void delete(Long ngcCodigo) {

        Optional.ofNullable(getById(ngcCodigo))
                .ifPresentOrElse(
                        dao::delete,
                        () -> {
                            throw new IllegalArgumentException("Erro ao deletar negócio");
                        }
                );
    }

    public List<NegocioDTO> getAll() {
        return dao.getAll();
    }

    public NegocioDTO salvar(NegocioDTO negocio) {
        try {
            NegocioEntity n = modelMapper.map(negocio, NegocioEntity.class);
            return new NegocioDTO(dao.save(n));
        } catch (Exception e) {
            throw new IllegalArgumentException("Erro ao salvar negocio");
        }
    }
}
