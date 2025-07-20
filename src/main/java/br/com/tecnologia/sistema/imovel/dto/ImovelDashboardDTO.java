package br.com.tecnologia.sistema.imovel.dto;

import lombok.Data;

@Data
public class ImovelDashboardDTO {

    private Long imvVisualizacao;
    private Long imvFavorito;
    private Long imvCompartilhamento;
    private Long totalImovel;
    private Long totalAtivo;
    private Long totalInativo;

    public ImovelDashboardDTO(Long imvVisualizacao, Long imvFavorito, Long imvCompartilhamento, Long totalImovel, Long totalAtivo, Long totalInativo) {
        this.imvVisualizacao = imvVisualizacao;
        this.imvFavorito = imvFavorito;
        this.imvCompartilhamento = imvCompartilhamento;
        this.totalImovel = totalImovel;
        this.totalAtivo = totalAtivo;
        this.totalInativo = totalInativo;
    }
}
