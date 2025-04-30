package br.com.tecnologia.sistema.pessoa.dto;

import br.com.tecnologia.sistema.pessoa.model.ContatoEntity;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ContatoDTO {

    private Long cntCodigo;
    private String cntTelefone;
    private String cntWhatsapp;
    private Boolean cntPrincipal;

    public ContatoDTO() {
    }

    public ContatoDTO(ContatoEntity contato) {
        this.cntCodigo = contato.getCntCodigo();
        this.cntTelefone = contato.getCntTelefone();
        this.cntWhatsapp = contato.getCntWhatsapp();
        this.cntPrincipal = contato.getCntPrincipal();
    }
}
