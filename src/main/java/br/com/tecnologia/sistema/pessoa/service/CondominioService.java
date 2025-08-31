package br.com.tecnologia.sistema.pessoa.service;

import br.com.tecnologia.sistema.pessoa.dto.CondominioDTO;
import br.com.tecnologia.sistema.pessoa.model.CondominioEntity;
import br.com.tecnologia.sistema.pessoa.repository.CondominioRepository;
import br.com.tecnologia.sistema.imovel.dto.PaginacaoDTO;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;


@Service
public class CondominioService {

    @Autowired
    private CondominioRepository dao;
    @Autowired
    private EnderecoService enderecoService;
    @Autowired
    private ModelMapper modelMapper;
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
        try {
            CondominioEntity c = modelMapper.map(condominio, CondominioEntity.class);
            c.setEndereco(enderecoService.getById(condominio.getEndereco().getEndCodigo()));
            return new CondominioDTO(dao.save(c));
        } catch (Exception e) {
            throw new IllegalArgumentException("Error ao salvar condominio");
        }
    }

    public CondominioDTO getById(Long conCodigo) {
        return dao.findById(conCodigo)
                  .map(entity -> modelMapper.map(entity, CondominioDTO.class))
                  .orElseGet(CondominioDTO::new);
    }

    public Page<CondominioDTO> getAllPaginado(PaginacaoDTO paginacao) {
        Pageable pageable = PageRequest.of(paginacao.getPage(), paginacao.getSize());
        return dao.getAllPaginado(pageable);
    }

    public void delete(Long conCodigo) {
        dao.findById(conCodigo).ifPresent(dao::delete);
    }
}
