package br.com.tecnologia.sistema.produto.dto;

import lombok.Data;

@Data
public class ImagensCodigoDTO {
    private Long imgCodigo;

    public ImagensCodigoDTO() {
    }

    public ImagensCodigoDTO(Long imgCodigo) {
        this.imgCodigo = imgCodigo;
    }
}
