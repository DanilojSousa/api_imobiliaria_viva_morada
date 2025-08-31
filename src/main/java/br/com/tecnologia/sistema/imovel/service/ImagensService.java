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

import java.util.*;


@Service
public class ImagensService {

    @Autowired
    private ImagensRepository dao;
    @Autowired
    private ImovelImagensService imovelImagensService;
    @Autowired
    private ModelMapper modelMapper;

    @Transactional
    public ImagensEntity salvar(ImagensDTO imagensDTO){
        try {
            ImagensEntity imagens = modelMapper.map(imagensDTO, ImagensEntity.class);
            return dao.save(imagens);
        } catch (Exception e) {
            throw new IllegalArgumentException("Erro ao salva imagens");
        }
    }
    public List<ImagensDTO> getAllPorImvCodigoDTO(Long imvCodigo){
        return dao.getAllPorImvCodigoDTO(imvCodigo);
    }

    public ImagensEntity getById(Long imgCodigo){
        return dao.findById(imgCodigo).orElseThrow(() -> new IllegalArgumentException("Imagem não encontrada"));
    }

    public List<ImagensEntity> getAllPorImvCodigo(Long imvCodigo){
        return dao.getAllPorImvCodigo(imvCodigo);
    }
    @Transactional
    public void deletar(Long imgCodigo){
        Optional.ofNullable(getById(imgCodigo))
                .ifPresentOrElse(
                        dao::delete,
                        () -> {
                            throw new IllegalArgumentException("Erro ao deletar imagens");
                        }
                );
    }

    public void deletarPorImvCodigo(Long imvCodigo){
        try {
            List<ImovelImagensEntity> listaImovelImagens = Optional.ofNullable(imovelImagensService.getAllPorImvCodigo(imvCodigo))
                    .orElse(Collections.emptyList());
            List<ImagensEntity> listaImagens = Optional.ofNullable(getAllPorImvCodigo(imvCodigo))
                    .orElse(Collections.emptyList());
            if (!listaImovelImagens.isEmpty()) {
                imovelImagensService.deletaAll(listaImovelImagens);
            }
            if (!listaImagens.isEmpty()) {
                deletaAll(listaImagens);
            }
        } catch (Exception e) {
            throw new IllegalArgumentException("Erro ao deletar as imagens");
        }
    }
    public List<ImagensCodigoDTO> getPorImvCodigo(Long imvCodigo){
        return dao.getPorImvCodigo(imvCodigo);
    }

    public byte[] getImagemPorImgCodigo(Long imgCodigo) {
        return dao.getImagemPorImgCodigo(imgCodigo);
    }

    public void salvarImagens(ImagensDTO img, ImovelEntity imovel) {
        try {
            ImagensEntity imagens = salvar(img);
            imovelImagensService.salvaImovlImagens(imagens, imovel, img.isImgPrincipal());
        } catch (Exception e) {
            throw new IllegalArgumentException("Erro ao salvar as imagens");
        }
    }

    public void deletaAll(List<ImagensEntity> imagens){
        dao.deleteAll(imagens);
    }

}
