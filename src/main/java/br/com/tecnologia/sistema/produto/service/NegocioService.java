package br.com.tecnologia.sistema.produto.service;

import br.com.tecnologia.sistema.produto.dto.LocalizacaoPraiaDTO;
import br.com.tecnologia.sistema.produto.dto.NegocioDTO;
import br.com.tecnologia.sistema.produto.dto.PaginacaoDTO;
import br.com.tecnologia.sistema.produto.model.NegocioEntity;
import br.com.tecnologia.sistema.produto.repository.NegocioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NegocioService {

    @Autowired
    private NegocioRepository dao;

    public List<NegocioDTO> getAllPorImovelAtivo(){
        return dao.getAllPorImovelAtivo();
    }
    public NegocioEntity getById(Long ngcCodigo){
        return dao.findById(ngcCodigo).orElse(null);
    }
    public NegocioDTO getByIdDTO(Long ngcCodigo) {
        return new NegocioDTO(getById(ngcCodigo));
    }

    public Page<NegocioDTO> getAllPaginado(PaginacaoDTO paginacao) {
        Pageable pageable = PageRequest.of(paginacao.getPage(), paginacao.getSize());
        return dao.getAllPaginado(pageable);
    }

    public void delete(Long ngcCodigo) {
        dao.delete(getById(ngcCodigo));
    }

    public List<NegocioDTO> getAll() {
        return dao.getAll();
    }

    public NegocioDTO salvar(NegocioDTO negocio) {
        NegocioEntity n = new NegocioEntity();
        if(negocio.getNgcCodigo() != null){
            n.setNgcCodigo(negocio.getNgcCodigo());
        }
        n.setNgcDescricao(negocio.getNgcDescricao());
        return new NegocioDTO(dao.save(n));
    }
}
