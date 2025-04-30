package br.com.tecnologia.sistema.produto.dto;

import lombok.Data;

@Data
public class PaginacaoDTO {
    private Integer page;
    private Integer size;
}
