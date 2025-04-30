package br.com.tecnologia.sistema.geral.dto;

import lombok.Data;

@Data
public class EnviaEmailExternoDTO {

    private String evmDestinatario;
    private String evmAssunto;
    private String evmConteudo;
    private String emaEmail;
    private String emaSenha;
    private String emaHost;
    private String emaPort;
    private String emaTlsProtocol;
    private String emaPrincipal;
    private String emaStarttls;
    private String emaSsl;
}
