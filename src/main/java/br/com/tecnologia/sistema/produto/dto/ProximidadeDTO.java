package br.com.tecnologia.sistema.produto.dto;

import br.com.tecnologia.sistema.produto.model.ProximidadeEntity;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ProximidadeDTO {

    private Long prxCodigo;
    private String prxDescricao;

    public ProximidadeDTO(ProximidadeEntity proximidade) {
        this.prxCodigo = proximidade.getPrxCodigo();
        this.prxDescricao = proximidade.getPrxDescricao();
    }
}
