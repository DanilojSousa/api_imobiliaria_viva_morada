package br.com.tecnologia.sistema.pessoa.service;

import br.com.tecnologia.sistema.acesso.model.UsuarioEnderecoEntity;
import br.com.tecnologia.sistema.acesso.model.UsuarioEntity;
import br.com.tecnologia.sistema.acesso.service.UsuarioEnderecoService;
import br.com.tecnologia.sistema.pessoa.dto.EnderecoDTO;
import br.com.tecnologia.sistema.pessoa.model.EnderecoEntity;
import br.com.tecnologia.sistema.pessoa.repository.EnderecoRepository;
import br.com.tecnologia.sistema.produto.dto.PaginacaoDTO;
import br.com.tecnologia.sistema.produto.model.ImovelEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EnderecoService {

    @Autowired
    private EnderecoRepository dao;
    @Autowired
    private CidadeService cidadeService;

    public EnderecoDTO salvar(EnderecoDTO endereco) {
        EnderecoEntity end = new EnderecoEntity();
        if(endereco.getEndCodigo() != null){
            end.setEndCodigo(endereco.getEndCodigo());
        }
        end.setEndEndereco(endereco.getEndEndereco());
        end.setEndBairro(endereco.getEndBairro());
        end.setEndNumero(endereco.getEndNumero());
        end.setEndComplemento(endereco.getEndComplemento());
        end.setEndCep(endereco.getEndCep());
        end.setCidade(cidadeService.getById(endereco.getCidade().getCidCodigo()));
        end = dao.save(end);
        return new EnderecoDTO(end);
    }
    public EnderecoEntity getById(Long endCodigo){
        return dao.findById(endCodigo).orElse(null);
    }

    public EnderecoDTO getByIdDTO(Long endCodigo){
        return dao.findById(endCodigo).map(EnderecoDTO::new).orElse(null);
    }

    public List<EnderecoDTO> getAllPorImovelAtivo(){
        return dao.getAllPorImovelAtivo();
    }
    public List<EnderecoDTO> getAllPorCidCodigo(Long cidCodigo) {
        return dao.getAllPorCidCodigo(cidCodigo);
    }

    public Page<EnderecoDTO> getAllPaginado(PaginacaoDTO paginacao) {
        Pageable pageable = PageRequest.of(paginacao.getPage(), paginacao.getSize());
        return dao.getAllPaginado(pageable);
    }

    public void delete(Long endCodigo) {
        dao.findById(endCodigo).ifPresent(endereco -> dao.delete(endereco));
    }

    public List<EnderecoDTO> getAll() {
        return dao.getAll();
    }

}
