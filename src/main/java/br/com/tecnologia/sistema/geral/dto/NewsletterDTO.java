package br.com.tecnologia.sistema.geral.dto;

import br.com.tecnologia.sistema.geral.model.NewsletterEntity;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class NewsletterDTO {
    private Long nwlCodigo;
    private String nwlEmail;

    public NewsletterDTO(NewsletterEntity newsletter) {
        this.nwlCodigo = newsletter.getNwlCodigo();
        this.nwlEmail = newsletter.getNwlEmail();
    }
}
