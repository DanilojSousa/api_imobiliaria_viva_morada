package br.com.tecnologia.sistema.pessoa.service;

import br.com.tecnologia.sistema.api.apiViaCep.ViaCepRetorno;
import br.com.tecnologia.sistema.api.service.ViaCepService;
import br.com.tecnologia.sistema.pessoa.dto.CidadeDTO;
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

@Service
public class EnderecoService {

    @Autowired
    private EnderecoRepository dao;
    @Autowired
    private CidadeService cidadeService;
    @Autowired
    private ViaCepService viaCepService;

    public EnderecoDTO salvar(EnderecoDTO endereco) {
        ModelMapper modelMapper = new ModelMapper();
        EnderecoEntity end = modelMapper.map(endereco, EnderecoEntity.class);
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

    public EnderecoDTO buscarEnderecoViaCep(String endCep) {
        try {
            ViaCepRetorno viaCep = viaCepService.buscarEnderecoViaCep(endCep);
            if(viaCep == null || viaCep.getCep() == null){
                throw new IllegalArgumentException("Endereço não encontrado para o CEP: " + endCep);
            }
            EnderecoDTO endereco = new EnderecoDTO(viaCep);
            endereco.setCidade(new CidadeDTO(cidadeService.getByCodigoIbge(Integer.parseInt(viaCep.getIbge()))));
            return endereco;
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Erro inesperado ao buscar endereço via CEP", e);
        }
    }
}
