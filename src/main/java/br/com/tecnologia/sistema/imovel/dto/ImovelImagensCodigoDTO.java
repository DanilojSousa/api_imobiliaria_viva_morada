package br.com.tecnologia.sistema.imovel.dto;

import lombok.Data;

@Data
public class ImovelImagensCodigoDTO {
    private Long imiCodigo;

    public ImovelImagensCodigoDTO() {
    }

    public ImovelImagensCodigoDTO(Long imiCodigo) {
        this.imiCodigo = imiCodigo;
    }
}
