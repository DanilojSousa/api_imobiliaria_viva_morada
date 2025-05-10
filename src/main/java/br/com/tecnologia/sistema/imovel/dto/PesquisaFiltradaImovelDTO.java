package br.com.tecnologia.sistema.imovel.dto;

import lombok.Data;

import java.util.List;

@Data
public class PesquisaFiltradaImovelDTO {
    private Long ngcCodigo;
    private List<Long> tpiCodigo;
    private List<Long> stiCodigo;
    private Double valorMinimo;
    private Double valorMaximo;
    private Double areaTotalMaximo;
    private Double areaTotalMinimo;
    private Long cidCodigo;
    private List<Long> endCodigo;
    private List<Long> conCodigo;
    private Integer imvDormitorio;
    private Integer imvSuite;
    private Integer imvGaragem;
    private boolean imvAceitaFinanciamento;
    private boolean imvMinhaCasaMinhaVida;
    private boolean imvMobiliado;
    private Long lcpCodigo;
    private boolean imvDestaque;
    private int page;
    private int size;
    private String ordenar;
}
