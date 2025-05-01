package br.com.tecnologia.sistema.imovel.dto;

import br.com.tecnologia.sistema.imovel.model.AreaLazerEntity;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AreaLazerDTO {

    private Long arlCodigo;
    private String arlDescricao;

    public AreaLazerDTO(AreaLazerEntity areaLazer) {
        this.arlCodigo = areaLazer.getArlCodigo();
        this.arlDescricao = areaLazer.getArlDescricao();
    }
}
