package br.com.tecnologia.sistema.pessoa.service;

import br.com.tecnologia.sistema.pessoa.dto.CidadeDTO;
import br.com.tecnologia.sistema.pessoa.dto.EstadoCidadeDTO;
import br.com.tecnologia.sistema.pessoa.dto.EstadoDTO;
import br.com.tecnologia.sistema.pessoa.model.EstadoEntity;
import br.com.tecnologia.sistema.pessoa.repository.EstadoRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EstadoService {

    @Autowired
    private EstadoRepository dao;
    @Autowired
    private CidadeService cidadeService;


    @Transactional
    public List<EstadoCidadeDTO> getAllPorImovelAtivo(){
        List<EstadoCidadeDTO> estados = dao.getAllPorImvovelAtivo();
        estados.forEach(estado -> {
            List<CidadeDTO> cidades = cidadeService.getAllPorEstCodigo(estado.getEstCodigo());
            if (cidades != null && !cidades.isEmpty()) {
                estado.getCidade().addAll(cidades);
            }
        });
        return estados;
    }

    public List<EstadoDTO> getAllDTO() {
        return dao.getAllDTO();
    }

    public EstadoEntity getByCodigoIbge(Integer estCodigoIbge) {
        return dao.findByEstCodigoIbge(estCodigoIbge);
    }

    public EstadoEntity salva(EstadoEntity estado){
        return dao.save(estado);
    }

    public List<EstadoEntity> getAll() {
        return dao.findAll();
    }
}
