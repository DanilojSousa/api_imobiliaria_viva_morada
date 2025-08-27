package br.com.tecnologia.sistema.pessoa.service;

import br.com.tecnologia.sistema.pessoa.dto.EnderecoDTO;
import br.com.tecnologia.sistema.pessoa.model.EnderecoEntity;
import br.com.tecnologia.sistema.pessoa.repository.EnderecoRepository;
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
public class EnderecoService {

    @Autowired
    private EnderecoRepository dao;
    @Autowired
    private CidadeService cidadeService;
    @Autowired
    private ModelMapper modelMapper;

    public EnderecoDTO salvar(EnderecoDTO endereco) {
        try{
            EnderecoEntity end = modelMapper.map(endereco, EnderecoEntity.class);
            end.setCidade(cidadeService.getById(endereco.getCidade().getCidCodigo()));
            return new EnderecoDTO(dao.save(end));
        } catch (Exception e) {
            throw new IllegalArgumentException("Erro ao salva endereço");
        }
    }
    public EnderecoEntity getById(Long endCodigo){
        return dao.findById(endCodigo)
                  .orElseThrow(() -> new IllegalArgumentException("Endereço não encontrado"));
    }

    public EnderecoDTO getByIdDTO(Long endCodigo){
        return dao.findById(endCodigo).map(EnderecoDTO::new)
				  .orElseThrow(() -> new IllegalArgumentException("Endereço não encontrado"));
    }

    public List<EnderecoDTO> getAllPorImovelAtivo(){
        return dao.getAllPorImovelAtivo();
    }
    public List<EnderecoDTO> getAllPorCidCodigo(Long cidCodigo) {
        return dao.getAllPorCidCodigo(cidCodigo);
    }

    public Page<EnderecoDTO> getAllPaginado(PaginacaoDTO paginacao) {
        Pageable pageable = PageRequest.of(paginacao.getPage(), paginacao.getSize());
        String pesquisa = Optional.ofNullable(paginacao.getPesquisa())
                                  .map(String::trim)
                                  .orElse("");
        if (!pesquisa.isEmpty()) {
            if (pesquisa.matches("\\d+")) {
                try {
                    Long endCodigo = Long.parseLong(pesquisa);
                    return dao.getAllPaginado(pageable, endCodigo);
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Código de endereço inválido: " + pesquisa, e);
                }
            }
            return dao.getAllPaginado(pageable, pesquisa);
        }
        return dao.getAllPaginado(pageable);
    }

    public void delete(Long endCodigo) {
        dao.findById(endCodigo).ifPresent(endereco -> dao.delete(endereco));
    }

    public List<EnderecoDTO> getAll() {
        return dao.getAll();
    }

}
