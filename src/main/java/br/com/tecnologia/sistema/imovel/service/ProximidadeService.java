package br.com.tecnologia.sistema.imovel.service;

import br.com.tecnologia.sistema.imovel.dto.PaginacaoDTO;
import br.com.tecnologia.sistema.imovel.dto.ProximidadeDTO;
import br.com.tecnologia.sistema.imovel.model.LocalizacaoPraiaEntity;
import br.com.tecnologia.sistema.imovel.model.ProximidadeEntity;
import br.com.tecnologia.sistema.imovel.repository.ProximidadeRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProximidadeService {

    @Autowired
    private ProximidadeRepository dao;
    @Autowired
    private ModelMapper modelMapper;

    public List<ProximidadeDTO> getAllPorImvCodigo(Long imvCodigo){
        return dao.getAllPorImvCodigo(imvCodigo);
    }
    public ProximidadeDTO salvarDTO(ProximidadeDTO proximidade){
        return new ProximidadeDTO(salvar(proximidade));
    }
    public ProximidadeEntity salvar(ProximidadeDTO proximidadeDTO){
        try {
            ProximidadeEntity prox = modelMapper.map(proximidadeDTO, ProximidadeEntity.class);
            return dao.save(prox);
        } catch (Exception e) {
            throw new IllegalArgumentException("Erro ao salvar proximidade");
        }
    }

    public List<ProximidadeDTO> getAll() {
        return dao.getAll();
    }

    public Page<ProximidadeDTO> getAllPaginado(PaginacaoDTO paginacao) {
        Pageable pageable = PageRequest.of(paginacao.getPage(), paginacao.getSize());
        return dao.getAllPaginado(pageable);
    }

    public void delete(Long prxCodigo) {
        Optional.ofNullable(getById(prxCodigo))
                .ifPresentOrElse(
                        dao::delete,
                        () -> {
                            throw new IllegalArgumentException("Erro ao deletar proximidade");
                        }
                );
    }

    public ProximidadeEntity getById(Long prxCodigo) {
        return dao.findById(prxCodigo).orElseThrow(() -> new IllegalArgumentException("Proximidade não foi encontrado"));
    }

    public ProximidadeDTO getByIdDTO(Long prxCodigo) {
        return new ProximidadeDTO(getById(prxCodigo));
    }
}
