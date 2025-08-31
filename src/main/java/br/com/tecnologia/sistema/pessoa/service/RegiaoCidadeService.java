package br.com.tecnologia.sistema.pessoa.service;

import br.com.tecnologia.sistema.pessoa.model.RegiaoCidadeEntity;
import br.com.tecnologia.sistema.pessoa.repository.RegiaoCidadeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RegiaoCidadeService {

    @Autowired
    private RegiaoCidadeRepository dao;

    public RegiaoCidadeEntity salva(RegiaoCidadeEntity regiao){
        return dao.save(regiao);
    }

    public RegiaoCidadeEntity getByCodigoIbge(Integer recCodigoIbge){
        return dao.findByRecCodigoIbge(recCodigoIbge);
    }
}
