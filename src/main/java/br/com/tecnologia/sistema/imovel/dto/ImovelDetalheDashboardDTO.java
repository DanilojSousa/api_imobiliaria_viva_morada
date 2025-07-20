package br.com.tecnologia.sistema.imovel.dto;

import br.com.tecnologia.sistema.imovel.model.ImovelEntity;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ImovelDetalheDashboardDTO {
    private Long imvCodigo;
    private String imvDescricao;
    private Boolean imvAtivo;
    private Long imvVisualizacao;
    private Long imvFavorito;
    private Long imvCompartilhamento;
    public ImovelDetalheDashboardDTO(){}
    public ImovelDetalheDashboardDTO(ImovelEntity imovel) {
        this.imvCodigo = imovel.getImvCodigo();
        this.imvDescricao = imovel.getImvDescricao();
        this.imvAtivo = imovel.getImvAtivo();
        this.imvVisualizacao = imovel.getImvVisualizacao();
        this.imvFavorito = imovel.getImvFavorito();
        this.imvCompartilhamento = imovel.getImvCompartilhamento();
    }
}
