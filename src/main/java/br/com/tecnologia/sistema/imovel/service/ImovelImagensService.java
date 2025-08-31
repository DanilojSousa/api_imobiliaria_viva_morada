package br.com.tecnologia.sistema.imovel.service;

import br.com.tecnologia.sistema.imovel.model.ImagensEntity;
import br.com.tecnologia.sistema.imovel.model.ImovelEntity;
import br.com.tecnologia.sistema.imovel.model.ImovelImagensEntity;
import br.com.tecnologia.sistema.imovel.repository.ImovelImagensRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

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
        return dao.findById(imiCodigo)
                .orElseThrow(() -> new IllegalArgumentException("Imóvel imagens não foi encontrado"));
    }

    @Transactional
    public void deletar(Long imiCodigo){
        Optional.ofNullable(getById(imiCodigo))
                .ifPresentOrElse(
                        dao::delete,
                        () ->{
                            throw new IllegalArgumentException("Erro ao deletar Imóvel Imagens");
                        }
                );
    }

    public void getDeletePorImvCodigo(Long imvCodigo) {
        dao.deleteAll(getAllPorImvCodigo(imvCodigo));
    }

    public void getDeletePorImvCodigoAndImgCodigo(Long imvCodigo, Long imgCodigo) {
        var imiCodigo = getByImvCodigoAndImgCodigo(imvCodigo, imgCodigo).getImiCodigo();
        deletar(imiCodigo);
    }

    private ImovelImagensEntity getByImvCodigoAndImgCodigo(Long imvCodigo, Long imgCodigo) {
        return dao.getByImvCodigoAndImgCodigo(imvCodigo, imgCodigo);
    }

    public void salvaImovlImagens(ImagensEntity imagens, ImovelEntity imovel, boolean imgPrincipal) {
        try{
            ImovelImagensEntity imovelImagens = new ImovelImagensEntity();
            imovelImagens.setImagens(imagens);
            imovelImagens.setImovel(imovel);
            imovelImagens.setImiPrincipal(imgPrincipal);
            salvar(imovelImagens);
        } catch (Exception e) {
            throw new IllegalArgumentException("Erro ao salvar imóvel imagens");
        }
    }

    public void deletaAll(List<ImovelImagensEntity> listaImovelImagens) {
        try{
            dao.deleteAll(listaImovelImagens);
        } catch (Exception e) {
            throw new IllegalArgumentException("Erro ao deletar imóvel imagens");
        }
    }
}
