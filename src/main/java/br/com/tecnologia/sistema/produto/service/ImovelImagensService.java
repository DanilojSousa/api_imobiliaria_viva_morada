package br.com.tecnologia.sistema.produto.service;

import br.com.tecnologia.sistema.produto.model.ImagensEntity;
import br.com.tecnologia.sistema.produto.model.ImovelEntity;
import br.com.tecnologia.sistema.produto.model.ImovelImagensEntity;
import br.com.tecnologia.sistema.produto.repository.ImovelImagensRepository;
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

    public void salvarEdicao(List<ImagensEntity> listaImagens, ImovelEntity imovel){
        listaImagens.forEach(x ->{
            ImovelImagensEntity imovelImagens = new ImovelImagensEntity();
            imovelImagens.setImovel(imovel);
            imovelImagens.setImagens(x);
            salvar(imovelImagens);
        });

    }

    public void editar(List<ImagensEntity> listaImagens, ImovelEntity imovel) {
        List<ImovelImagensEntity> imovelImagensAtual = getAllPorImvCodigo(imovel.getImvCodigo());
        imovelImagensAtual.forEach(x -> deletar(getById(x.getImiCodigo())));
        salvarEdicao(listaImagens, imovel);
    }

    public List<ImovelImagensEntity> getAllPorImvCodigo(Long imvCodigo){
        return dao.getAllPorImvCodigo(imvCodigo);
    }

    public ImovelImagensEntity getById(Long imiCodigo){
        return dao.findById(imiCodigo).orElse(null);
    }

    @Transactional
    public void deletar(ImovelImagensEntity imovelImagens){
        dao.delete(getById(imovelImagens.getImiCodigo()));
    }

    public void getDeletePorImvCodigo(Long imvCodigo) {
        dao.deleteAll(getAllPorImvCodigo(imvCodigo));
    }

    public void getDeletePorImvCodigoAndImgCodigo(Long imvCodigo, Long imgCodigo) {
        deletar(getByImvCodigoAndImgCodigo(imvCodigo, imgCodigo));
    }

    private ImovelImagensEntity getByImvCodigoAndImgCodigo(Long imvCodigo, Long imgCodigo) {
        return dao.getByImvCodigoAndImgCodigo(imvCodigo, imgCodigo);
    }
}
