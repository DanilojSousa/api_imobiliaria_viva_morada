package br.com.tecnologia.sistema.imovel.dto;

import br.com.tecnologia.sistema.imovel.model.ImovelEntity;
import lombok.Data;

@Data
public class ImovelOportunidadeDTO {
    private Long imvCodigo;
    private String imvDescricao;
    private Double imvValor;
    private String imvObservacao;
    private Long imgCodigo;

    public ImovelOportunidadeDTO(ImovelEntity imovel, Long imgCodigo) {
        this.imvCodigo = imovel.getImvCodigo();
        this.imvDescricao = imovel.getImvDescricao();
        this.imvValor = imovel.getImvValor();
        this.imvObservacao = imovel.getImvObservacao();
        this.imgCodigo = imgCodigo;
    }
}
