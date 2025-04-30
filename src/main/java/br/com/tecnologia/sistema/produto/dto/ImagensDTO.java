package br.com.tecnologia.sistema.produto.dto;

import br.com.tecnologia.sistema.produto.model.ImagensEntity;
import lombok.Data;

import java.util.Base64;

@Data
public class ImagensDTO {

    private Long imgCodigo;
    private String imgImagem;
    private Boolean imgPrincipal;

    public ImagensDTO() {
    }

    public ImagensDTO(ImagensEntity imagens) {
        this.imgCodigo = imagens.getImgCodigo();
        this.imgImagem = Base64.getEncoder().encodeToString(imagens.getImgImagem());
        this.imgPrincipal = imagens.getImgPrincipal();
    }
}
