package br.com.tecnologia.sistema.pessoa.service;

import br.com.tecnologia.sistema.pessoa.dto.CidadeDTO;
import br.com.tecnologia.sistema.pessoa.model.CidadeEntity;
import br.com.tecnologia.sistema.pessoa.model.EstadoEntity;
import br.com.tecnologia.sistema.pessoa.repository.CidadeRepository;
import br.com.tecnologia.sistema.util.IbgeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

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

}
