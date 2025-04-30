package br.com.tecnologia.sistema.produto.dto;

import br.com.tecnologia.sistema.produto.model.LocalizacaoPraiaEntity;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LocalizacaoPraiaDTO {
    private Long lcpCodigo;
    private String lcpDescricao;

    public LocalizacaoPraiaDTO() {
    }

    public LocalizacaoPraiaDTO(LocalizacaoPraiaEntity localizacaoPraia) {
        this.lcpCodigo = localizacaoPraia.getLcpCodigo();
        this.lcpDescricao = localizacaoPraia.getLcpDescricao();
    }
}
