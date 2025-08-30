package br.com.tecnologia.sistema.pessoa.service;

import br.com.tecnologia.sistema.pessoa.model.RegiaoEstadoEntity;
import br.com.tecnologia.sistema.pessoa.repository.RegiaoEstadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RegiaoEstadoService {

    @Autowired
    private RegiaoEstadoRepository dao;

    public RegiaoEstadoEntity salva(RegiaoEstadoEntity regiaoEstado){
        return dao.save(regiaoEstado);
    }

    public RegiaoEstadoEntity getByCodigoIbge(Integer reeCodigoIbge){
        return dao.findByReeCodigoIbge(reeCodigoIbge);
    }
}
