package br.com.tecnologia.sistema.imovel.dto;

import br.com.tecnologia.sistema.imovel.model.ImagensEntity;
import br.com.tecnologia.sistema.imovel.model.ImovelImagensEntity;
import lombok.Data;

import java.util.Base64;

@Data
public class ImagensDTO {

    private Long imgCodigo;
    private String imgImagem;
    private boolean imgPrincipal;

    public ImagensDTO() {
    }

    public ImagensDTO(ImovelImagensEntity imovelImagens) {
        this.imgCodigo = imovelImagens.getImagens().getImgCodigo();
        this.imgImagem = Base64.getEncoder().encodeToString(imovelImagens.getImagens().getImgImagem());
        this.imgPrincipal = imovelImagens.isImiPrincipal();
    }

}
