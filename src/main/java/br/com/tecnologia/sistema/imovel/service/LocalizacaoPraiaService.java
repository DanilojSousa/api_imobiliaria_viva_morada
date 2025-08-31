package br.com.tecnologia.sistema.imovel.service;

import br.com.tecnologia.sistema.imovel.dto.LocalizacaoPraiaDTO;
import br.com.tecnologia.sistema.imovel.dto.PaginacaoDTO;
import br.com.tecnologia.sistema.imovel.model.ImagensEntity;
import br.com.tecnologia.sistema.imovel.model.LocalizacaoPraiaEntity;
import br.com.tecnologia.sistema.imovel.repository.LocalizacaoPraiaRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LocalizacaoPraiaService {

    @Autowired
    private LocalizacaoPraiaRepository dao;

    @Autowired
    private ModelMapper modelMapper;

    public LocalizacaoPraiaEntity getById(Long lcpCodigo){
        return dao.findById(lcpCodigo)
                  .orElseThrow(() -> new IllegalArgumentException("Localizacao praia não encontrado"));
    }

    public LocalizacaoPraiaDTO getByIdDTO(Long lcpCodigo) {
        return new LocalizacaoPraiaDTO(getById(lcpCodigo));
    }

    public Page<LocalizacaoPraiaDTO> getAllPaginado(PaginacaoDTO paginacao) {
        Pageable pageable = PageRequest.of(paginacao.getPage(), paginacao.getSize());
        return dao.getAllPaginado(pageable);
    }

    public void delete(Long lcpCodigo) {
        dao.delete(getById(lcpCodigo));
    }

    public List<LocalizacaoPraiaDTO> getAll() {
        return dao.getAll();
    }

    public LocalizacaoPraiaDTO salvar(LocalizacaoPraiaDTO localizacaoPraia) {
        try {
            LocalizacaoPraiaEntity lp = modelMapper.map(localizacaoPraia, LocalizacaoPraiaEntity.class);
            return new LocalizacaoPraiaDTO(dao.save(lp));
        } catch (Exception e) {
            throw new IllegalArgumentException("Erro ao salvar a localização praia");
        }
    }
}
