package br.com.tecnologia.sistema.imovel.service;

import br.com.tecnologia.sistema.imovel.dto.ImagensCodigoDTO;
import br.com.tecnologia.sistema.imovel.dto.ImagensDTO;
import br.com.tecnologia.sistema.imovel.model.AreaLazerEntity;
import br.com.tecnologia.sistema.imovel.model.ImagensEntity;
import br.com.tecnologia.sistema.imovel.model.ImovelEntity;
import br.com.tecnologia.sistema.imovel.model.ImovelImagensEntity;
import br.com.tecnologia.sistema.imovel.repository.ImagensRepository;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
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
    public ImagensEntity salvar(ImagensDTO imagensDTO){
        ModelMapper modelMapper = new ModelMapper();
        ImagensEntity imagens = modelMapper.map(imagensDTO, ImagensEntity.class);
        return dao.save(imagens);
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
    public void deletar(Long imgCodigo){
        ImagensEntity imagens = getById(imgCodigo);
        if(imagens != null){
            dao.delete(imagens);
        }
    }

    public void deletarPorimvCodigo(Long imvCodigo){
        List<ImovelImagensEntity> listaImovelImagens = imovelImagensService.getAllPorImvCodigo(imvCodigo);
        listaImovelImagens.forEach(x-> imovelImagensService.deletar(x.getImiCodigo()));
        listaImovelImagens.forEach(x -> deletar(getById(x.getImagens().getImgCodigo()).getImgCodigo()));
    }
    public List<ImagensCodigoDTO> getPorImvCodigo(Long imvCodigo){
        return dao.getPorImvCodigo(imvCodigo);
    }

    public byte[] getImagemPorImvCodigo(Long imgCodigo) {
        return dao.getImagemPorImvCodigo(imgCodigo);
    }

    public void salvarImagens(ImagensDTO img, ImovelEntity imovel) {
        ImagensEntity imagens = salvar(img);
        imovelImagensService.salvaImovlImagens(imagens, imovel, img.isImgPrincipal());
    }
}
