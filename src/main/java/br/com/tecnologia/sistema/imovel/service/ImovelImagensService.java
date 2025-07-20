package br.com.tecnologia.sistema.imovel.service;

import br.com.tecnologia.sistema.imovel.model.ImagensEntity;
import br.com.tecnologia.sistema.imovel.model.ImovelEntity;
import br.com.tecnologia.sistema.imovel.model.ImovelImagensEntity;
import br.com.tecnologia.sistema.imovel.repository.ImovelImagensRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ImovelImagensService {

    @Autowired
    private ImovelImagensRepository dao;

    @Transactional
    public ImovelImagensEntity salvar(ImovelImagensEntity imovelImagens){
        return dao.save(imovelImagens);
    }

    public List<ImovelImagensEntity> getAllPorImvCodigo(Long imvCodigo){
        return dao.getAllPorImvCodigo(imvCodigo);
    }

    public ImovelImagensEntity getById(Long imiCodigo){
        return dao.findById(imiCodigo).orElse(null);
    }

    @Transactional
    public void deletar(Long imiCodigo){
        dao.delete(getById(imiCodigo));
    }

    public void getDeletePorImvCodigo(Long imvCodigo) {
        List<ImovelImagensEntity> litaImovelImagens = getAllPorImvCodigo(imvCodigo);
        if(!litaImovelImagens.isEmpty()){
            dao.deleteAll();
        }
    }

    public void getDeletePorImvCodigoAndImgCodigo(Long imvCodigo, Long imgCodigo) {
        deletar(getByImvCodigoAndImgCodigo(imvCodigo, imgCodigo).getImiCodigo());
    }

    private ImovelImagensEntity getByImvCodigoAndImgCodigo(Long imvCodigo, Long imgCodigo) {
        return dao.getByImvCodigoAndImgCodigo(imvCodigo, imgCodigo);
    }

    public void salvaImovlImagens(ImagensEntity imagens, ImovelEntity imovel, boolean imgPrincipal) {
        ImovelImagensEntity imovelImagens = new ImovelImagensEntity();
        imovelImagens.setImagens(imagens);
        imovelImagens.setImovel(imovel);
        imovelImagens.setImiPrincipal(imgPrincipal);
        salvar(imovelImagens);
    }
}
