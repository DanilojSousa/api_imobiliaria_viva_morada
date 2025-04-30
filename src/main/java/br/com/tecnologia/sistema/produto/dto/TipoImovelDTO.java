package br.com.tecnologia.sistema.produto.dto;

import br.com.tecnologia.sistema.produto.model.TipoImovelEntity;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TipoImovelDTO {

    private Long tpiCodigo;
    private String tpiDescricao;

    public TipoImovelDTO() {
    }

    public TipoImovelDTO(TipoImovelEntity tipoImovel) {
        this.tpiCodigo = tipoImovel.getTpiCodigo();
        this.tpiDescricao = tipoImovel.getTpiDescricao();
    }
}
