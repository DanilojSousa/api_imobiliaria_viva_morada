package br.com.tecnologia.sistema.produto.dto;

import br.com.tecnologia.sistema.produto.model.SituacaoImovelEntity;
import lombok.Data;

@Data
public class SituacaoImovelDTO {
    private Long stiCodigo;
    private String stiDescricao;

    public SituacaoImovelDTO() {
    }

    public SituacaoImovelDTO(SituacaoImovelEntity situacaoImovel) {
        this.stiCodigo = situacaoImovel.getStiCodigo();
        this.stiDescricao = situacaoImovel.getStiDescricao();
    }
}
