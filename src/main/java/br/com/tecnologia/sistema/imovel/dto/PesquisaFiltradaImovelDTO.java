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
    private Boolean imvAceitaFinanciamento;
    private Boolean imvMinhaCasaMinhaVida;
    private Boolean imvMobiliado;
    private Long lcpCodigo;
    private Boolean imvDestaque;
    private int page;
    private int size;
    private Integer filter;
    private String ordenar;
    private Long usrCodigo;
    private Boolean user;
    private String pesquisa;
}
