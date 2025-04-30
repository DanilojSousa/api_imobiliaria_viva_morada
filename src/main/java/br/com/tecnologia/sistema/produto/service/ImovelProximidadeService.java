package br.com.tecnologia.sistema.produto.service;

import br.com.tecnologia.sistema.produto.model.ImovelEntity;
import br.com.tecnologia.sistema.produto.model.ImovelProximidadeEntity;
import br.com.tecnologia.sistema.produto.model.ProximidadeEntity;
import br.com.tecnologia.sistema.produto.repository.ImovelProximidadeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ImovelProximidadeService {

    @Autowired
    private ImovelProximidadeRepository dao;
    public ImovelProximidadeEntity salvar(ProximidadeEntity proximidade, ImovelEntity imovel) {
        ImovelProximidadeEntity imovelProximidade = getByPorImvCodigoAndarlCodigo(imovel.getImvCodigo(), proximidade.getPrxCodigo());
        if(imovelProximidade == null){
            imovelProximidade = new ImovelProximidadeEntity();
        }
        imovelProximidade.setImovel(imovel);
        imovelProximidade.setProximidade(proximidade);
        return dao.save(imovelProximidade);
    }

    public ImovelProximidadeEntity getByPorImvCodigoAndarlCodigo(Long imvCodigo, Long prxCodigo) {
        return dao.getByPorImvCodigoAndarlCodigo(imvCodigo, prxCodigo);
    }

    public void delete(ImovelProximidadeEntity imovelProximidade){
        dao.delete(imovelProximidade);
    }
    public void delePorImvCOdigo(Long imvCodigo) {
        for (ImovelProximidadeEntity imovelProximidade: getAllPorImvCodigo(imvCodigo)){
            delete(imovelProximidade);
        }
    }

    public List<ImovelProximidadeEntity> getAllPorImvCodigo(Long imvCodigo) {
        return dao.getAllPorImvCodigo(imvCodigo);
    }
}
