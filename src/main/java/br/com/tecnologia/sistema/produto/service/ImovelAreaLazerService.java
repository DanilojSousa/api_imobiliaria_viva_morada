package br.com.tecnologia.sistema.produto.service;

import br.com.tecnologia.sistema.produto.dto.AreaLazerDTO;
import br.com.tecnologia.sistema.produto.model.AreaLazerEntity;
import br.com.tecnologia.sistema.produto.model.ImovelAreaLazerEntity;
import br.com.tecnologia.sistema.produto.model.ImovelEntity;
import br.com.tecnologia.sistema.produto.repository.ImovelAreaLazerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ImovelAreaLazerService {

    @Autowired
    private ImovelAreaLazerRepository dao;

    public ImovelAreaLazerEntity salvar(AreaLazerEntity areaLazer, ImovelEntity imovel) {
        ImovelAreaLazerEntity imovelAreaLazer = getByPorImvCodigoAndArlCodigo(imovel.getImvCodigo(), areaLazer.getArlCodigo());
        if(imovelAreaLazer == null){
            imovelAreaLazer = new ImovelAreaLazerEntity();
        }
        imovelAreaLazer.setImovel(imovel);
        imovelAreaLazer.setAreaLazer(areaLazer);
        return dao.save(imovelAreaLazer);
    }

    public ImovelAreaLazerEntity getByPorImvCodigoAndArlCodigo(Long imvCodigo, Long arlCodigo) {
        return dao.getByPorImvCodigoAndArlCodigo(imvCodigo, arlCodigo);
    }

    public void delete(ImovelAreaLazerEntity imovelAreaLazer){
        dao.delete(imovelAreaLazer);
    }

    public void deletePorImvCodigo(Long imvCodigo) {
        for (ImovelAreaLazerEntity imovelAreaLazer: getAllPorImvCodigo(imvCodigo)){
            delete(imovelAreaLazer);
        }
    }

    private List<ImovelAreaLazerEntity> getAllPorImvCodigo(Long imvCodigo) {
        return dao.getAllPorImvCodigo(imvCodigo);
    }
}
