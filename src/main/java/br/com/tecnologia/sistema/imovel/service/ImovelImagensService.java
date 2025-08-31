package br.com.tecnologia.sistema.imovel.service;

import br.com.tecnologia.sistema.imovel.dto.ImovelImagensCodigoDTO;
import br.com.tecnologia.sistema.imovel.dto.ImovelImagensDTO;
import br.com.tecnologia.sistema.imovel.model.ImovelEntity;
import br.com.tecnologia.sistema.imovel.model.ImovelImagensEntity;
import br.com.tecnologia.sistema.imovel.repository.ImovelImagensRepository;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ImovelImagensService {

    @Autowired
    private ImovelImagensRepository dao;
    @Autowired
    private ModelMapper modelMapper;

    @Transactional
    public ImovelImagensEntity salvar(ImovelImagensEntity imovelImagens){
        return dao.save(imovelImagens);
    }

    public List<ImovelImagensEntity> getAllPorImvCodigo(Long imvCodigo){
        return dao.getAllPorImvCodigo(imvCodigo);
    }

    public ImovelImagensEntity getById(Long imiCodigo){
        return dao.findById(imiCodigo)
                .orElseThrow(() -> new IllegalArgumentException("Imagem não foi encontrado"));
    }

    @Transactional
    public void deletar(Long imiCodigo){
        Optional.ofNullable(getById(imiCodigo))
                .ifPresentOrElse(
                        dao::delete,
                        () ->{
                            throw new IllegalArgumentException("Erro ao deletar  Imagem");
                        }
                );
    }

    public void deletePorImvCodigo(Long imvCodigo) {
        Optional.ofNullable(getAllPorImvCodigo(imvCodigo))
                .ifPresentOrElse(
                        this::deletaAll,
                        () -> {
                            throw new IllegalArgumentException(String.format("Erro ao deletar as imagens do imovel: %s", imvCodigo));
                        }
                );
    }
    @Transactional
    public void salvaImovelImagens(ImovelImagensDTO imovelImagensDTO, ImovelEntity imovel) {
        try{
            ImovelImagensEntity imovelImagens = modelMapper.map(imovelImagensDTO, ImovelImagensEntity.class);
            imovelImagens.setImovel(imovel);
            salvar(imovelImagens);
        } catch (Exception e) {
            throw new IllegalArgumentException("Erro ao salvar a imagem");
        }
    }

    public void deletaAll(List<ImovelImagensEntity> listaImovelImagens) {
        Optional.ofNullable(listaImovelImagens)
                .ifPresentOrElse(
                        dao::deleteAll,
                        () -> {
                              throw  new IllegalArgumentException("Erro ao deletar as imagens");
                        }
                );
    }

    public List<ImovelImagensDTO> getAllPorImvCodigoDTO(Long imvCodigo){
        return dao.getAllPorImvCodigoDTO(imvCodigo);
    }

    public List<ImovelImagensCodigoDTO> getPorImvCodigo(Long imvCodigo){
        return dao.getPorImvCodigo(imvCodigo);
    }

    public byte[] getImagemPorImiCodigo(Long imiCodigo) {
        return dao.getImagemPorImiCodigo(imiCodigo);
    }
}
