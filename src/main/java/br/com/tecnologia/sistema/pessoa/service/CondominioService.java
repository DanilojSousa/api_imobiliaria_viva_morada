package br.com.tecnologia.sistema.pessoa.service;

import br.com.tecnologia.sistema.pessoa.dto.CondominioDTO;
import br.com.tecnologia.sistema.pessoa.dto.EnderecoDTO;
import br.com.tecnologia.sistema.pessoa.model.CondominioEntity;
import br.com.tecnologia.sistema.pessoa.repository.CondominioRepository;
import br.com.tecnologia.sistema.produto.dto.PaginacaoDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class CondominioService {

    @Autowired
    private CondominioRepository dao;

    @Autowired
    private EnderecoService enderecoService;
    public List<CondominioDTO> getAllPorEndCodigo(Long endCodigo) {
        return dao.getAllPorEndCodigo(endCodigo);
    }

    public List<CondominioDTO> getAllPorImovelAtivo() {
        return dao.getAllPorImovelAtivo();
    }
    public List<CondominioDTO> getAllPorEnderecos(List<Long>  enderecos) {
        return dao.getAllPorEnderecos(enderecos);
    }

    public CondominioDTO salvar(CondominioDTO condominio) {
        CondominioEntity c = new CondominioEntity();
        if(condominio.getConCodigo() != null){
            c.setConCodigo(condominio.getConCodigo());
        };
        c.setConDescricao(condominio.getConDescricao());
        c.setEndereco(enderecoService.getById(condominio.getEndereco().getEndCodigo()));
        return new CondominioDTO(dao.save(c));
    }

    public CondominioDTO getById(Long conCodigo) {
        CondominioEntity condominio = dao.findById(conCodigo).orElse(null);
        if(condominio != null){
            return new CondominioDTO(condominio);
        }
        return new CondominioDTO();
    }

    public Page<CondominioDTO> getAllPaginado(PaginacaoDTO paginacao) {
        Pageable pageable = PageRequest.of(paginacao.getPage(), paginacao.getSize());
        return dao.getAllPaginado(pageable);
    }

    public void delete(Long conCodigo) {
        CondominioEntity condominio = dao.findById(conCodigo).orElse(null);
        if(condominio != null){
            dao.delete(condominio);
        }
    }
}
