package br.com.tecnologia.sistema.imovel.dto;

import br.com.tecnologia.sistema.imovel.model.ImovelImagensEntity;
import lombok.Data;

@Data
public class ImovelImagensDTO {

    private Long imiCodigo;
    private byte[] imiImagem;
    private boolean imgPrincipal;

    public ImovelImagensDTO() {
    }

    public ImovelImagensDTO(ImovelImagensEntity imovelImagens) {
        this.imiCodigo = imovelImagens.getImiCodigo();
        this.imiImagem = imovelImagens.getImiImagem();
        this.imgPrincipal = imovelImagens.isImiPrincipal();
    }

}
