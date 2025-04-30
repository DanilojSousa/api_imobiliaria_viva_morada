package br.com.tecnologia.sistema.produto.dto;

import br.com.tecnologia.sistema.produto.model.NegocioEntity;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class NegocioDTO {
    private Long ngcCodigo;
    private String ngcDescricao;

    public NegocioDTO() {
    }

    public NegocioDTO(NegocioEntity negocio) {
        this.ngcCodigo = negocio.getNgcCodigo();
        this.ngcDescricao = negocio.getNgcDescricao();
    }
}
