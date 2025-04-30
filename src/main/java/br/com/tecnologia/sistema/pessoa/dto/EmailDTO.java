package br.com.tecnologia.sistema.pessoa.dto;

import br.com.tecnologia.sistema.pessoa.model.EmailEntity;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class EmailDTO {
    private Long emaCodigo;
    private String emaEmail;
    private String emaSenha;
    private String emaHost;
    private String emaPort;
    private String emaTlsProtocol;
    private Boolean emaPrincipal;
    private Boolean emaStarttls;
    private Boolean emaSsl;

    public EmailDTO() {
    }

    public EmailDTO(EmailEntity email) {
        this.emaCodigo = email.getEmaCodigo();
        this.emaEmail = email.getEmaEmail();
        this.emaSenha = email.getEmaSenha();
        this.emaHost = email.getEmaHost();
        this.emaPort = email.getEmaPort();
        this.emaTlsProtocol = email.getEmaTlsProtocol();
        this.emaPrincipal = email.getEmaPrincipal();
        this.emaStarttls = email.getEmaStarttls();
        this.emaSsl = email.getEmaSsl();
    }
}
