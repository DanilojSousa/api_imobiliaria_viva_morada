package br.com.tecnologia.sistema.pessoa.service;

import br.com.tecnologia.sistema.pessoa.dto.CidadeDTO;
import br.com.tecnologia.sistema.pessoa.model.CidadeEntity;
import br.com.tecnologia.sistema.pessoa.repository.CidadeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CidadeService {

    @Autowired
    private CidadeRepository dao;

    public CidadeEntity getById(Long cidCodigo){
        return dao.findById(cidCodigo)
                  .orElseThrow(() -> new IllegalArgumentException("Cidade não encontrada"));
    }

    public List<CidadeDTO> getAllPorEstCodigo(Long estCodigo) {
        return dao.getAllPorEstCodigo(estCodigo);
    }

    public List<CidadeDTO> getAllPorEstCodigoGeral(Long estCodigo) {
        return dao.getAllPorEstCodigoGeral(estCodigo);
    }

    public CidadeEntity getByCodigoIbge(Integer cidCodigoIbge) {
        return dao.findByCidCodigoIbge(cidCodigoIbge);
    }

    public CidadeEntity salva(CidadeEntity cidade) {
        return dao.save(cidade);
    }
}
