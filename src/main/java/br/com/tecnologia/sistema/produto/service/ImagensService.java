package br.com.tecnologia.sistema.produto.service;

import br.com.tecnologia.sistema.produto.dto.ImagensCodigoDTO;
import br.com.tecnologia.sistema.produto.dto.ImagensDTO;
import br.com.tecnologia.sistema.produto.model.ImagensEntity;
import br.com.tecnologia.sistema.produto.model.ImovelImagensEntity;
import br.com.tecnologia.sistema.produto.repository.ImagensRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Base64;
import java.util.List;


@Service
public class ImagensService {

    @Autowired
    private ImagensRepository dao;

    @Autowired
    private ImovelImagensService imovelImagensService;

    @Transactional
    public List<ImagensEntity> salvar(List<ImagensDTO> imagensDTO){
        List<ImagensEntity> listaImagens = new ArrayList<>();
        if(imagensDTO == null || imagensDTO.isEmpty()){
            return listaImagens;
        }
        for (ImagensDTO img :imagensDTO) {
            ImagensEntity imagens = new ImagensEntity();
            if(img.getImgCodigo() != null){
                imagens.setImgCodigo(img.getImgCodigo());
            }
            imagens.setImgPrincipal(img.getImgPrincipal());
            imagens.setImgImagem(Base64.getDecoder().decode(img.getImgImagem()));
            ImagensEntity imagem = dao.save(imagens);
            listaImagens.add(imagem);
        }
        return listaImagens;
    }
    public List<ImagensDTO> getAllPorImvCodigoDTO(Long imvCodigo){
        return dao.getAllPorImvCodigoDTO(imvCodigo);
    }
    public ImagensEntity getById(Long imgCodigo){
        return dao.findById(imgCodigo).orElse(null);
    }

    public List<ImagensEntity> getAllPorImvCodigo(Long imvCodigo){
        return dao.getAllPorImvCodigo(imvCodigo);
    }
    @Transactional
    public void deletar(ImagensEntity imagens){
        dao.delete(imagens);
    }

    public void deletarPorimvCodigo(Long imvCodigo){
        List<ImovelImagensEntity> listaImovelImagens = imovelImagensService.getAllPorImvCodigo(imvCodigo);
        listaImovelImagens.forEach(x-> imovelImagensService.deletar(x));
        listaImovelImagens.forEach(x -> deletar(getById(x.getImagens().getImgCodigo())));
    }
    public List<ImagensCodigoDTO> getPorImvCodigo(Long imvCodigo){
        return dao.getPorImvCodigo(imvCodigo);
    }

    public byte[] getImagemPorImvCodigo(Long imgCodigo) {
        return dao.getImagemPorImvCodigo(imgCodigo);
    }
}
