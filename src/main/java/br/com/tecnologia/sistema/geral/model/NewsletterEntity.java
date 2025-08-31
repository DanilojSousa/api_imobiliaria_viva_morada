package br.com.tecnologia.sistema.geral.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "newsletter", schema = "geral")
public class NewsletterEntity implements Serializable {
    private static final long serialVersionUID = 1L;
    private Long nwlCodigo;
    private String nwlEmail;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "newsletter_seq")
    @SequenceGenerator(name = "newsletter_seq", sequenceName = "newsletter_seq", allocationSize = 1)
    @Column(name = "nwl_codigo")
    public Long getNwlCodigo() {
        return nwlCodigo;
    }

    public void setNwlCodigo(Long nwlCodigo) {
        this.nwlCodigo = nwlCodigo;
    }
    @NotNull(message = "O e-mail não pode ser nulo")
    @Email(message = "E-mail não é válido")
    @Column(name = "nwl_email", unique = true)
    public String getNwlEmail() {
        return nwlEmail;
    }

    public void setNwlEmail(String nwlEmail) {
        this.nwlEmail = nwlEmail;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        NewsletterEntity that = (NewsletterEntity) o;
        return Objects.equals(nwlCodigo, that.nwlCodigo);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(nwlCodigo);
    }
}
