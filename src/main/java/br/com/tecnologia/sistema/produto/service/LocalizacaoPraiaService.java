package br.com.tecnologia.sistema.produto.service;

import br.com.tecnologia.sistema.produto.dto.LocalizacaoPraiaDTO;
import br.com.tecnologia.sistema.produto.dto.PaginacaoDTO;
import br.com.tecnologia.sistema.produto.model.LocalizacaoPraiaEntity;
import br.com.tecnologia.sistema.produto.repository.LocalizacaoPraiaRepository;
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

    public LocalizacaoPraiaEntity getById(Long lcpCodigo){
        return dao.findById(lcpCodigo).orElse(null);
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
        LocalizacaoPraiaEntity lp = new LocalizacaoPraiaEntity();
        if(localizacaoPraia.getLcpCodigo() != null){
            lp.setLcpCodigo(localizacaoPraia.getLcpCodigo());
        }
        lp.setLcpDescricao(localizacaoPraia.getLcpDescricao());
        return new LocalizacaoPraiaDTO(dao.save(lp));
    }
}
