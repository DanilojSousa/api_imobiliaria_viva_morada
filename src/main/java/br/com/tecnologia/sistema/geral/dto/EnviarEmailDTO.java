package br.com.tecnologia.sistema.geral.dto;

import lombok.Data;

@Data
public class EnviarEmailDTO {

    private String evmDestinatario;
    private String evmAssunto;
    private String evmConteudo;
}
