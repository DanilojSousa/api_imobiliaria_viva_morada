package br.com.tecnologia.sistema.imovel.dto;

import lombok.Data;

@Data
public class PaginacaoDTO {
    private Integer page;
    private Integer size;
    private String pesquisa;
}
