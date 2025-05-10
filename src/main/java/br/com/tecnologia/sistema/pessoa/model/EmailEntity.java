package br.com.tecnologia.sistema.pessoa.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "email", schema = "pessoa")
public class EmailEntity implements Serializable {

    private Long emaCodigo;
    private String emaEmail;
    private String emaSenha;
    private String emaHost;
    private String emaPort;
    private String emaTlsProtocol;
    private boolean emaPrincipal;
    private boolean emaStarttls;
    private boolean emaSsl;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "email_seq")
    @SequenceGenerator(name = "email_seq", sequenceName = "pessoa_email_seq", allocationSize = 1)
    @Column(name = "ema_codigo")
    public Long getEmaCodigo() {
        return emaCodigo;
    }

    public void setEmaCodigo(Long emaCodigo) {
        this.emaCodigo = emaCodigo;
    }
    @NotNull(message = "O e-mail não pode ser nulo")
    @Email(message = "E-mail deve ser válido")
    @Column(name = "ema_email", unique = true)
    public String getEmaEmail() {
        return emaEmail;
    }

    public void setEmaEmail(String emaEmail) {
        this.emaEmail = emaEmail;
    }
    @Column(name = "ema_senha")
    public String getEmaSenha() {
        return emaSenha;
    }

    public void setEmaSenha(String emaSenha) {
        this.emaSenha = emaSenha;
    }
    @Column(name = "ema_host")
    public String getEmaHost() {
        return emaHost;
    }
    public void setEmaHost(String emaHost) {
        this.emaHost = emaHost;
    }
    @Column(name = "ema_port")
    public String getEmaPort() {
        return emaPort;
    }
    public void setEmaPort(String emaPort) {
        this.emaPort = emaPort;
    }
    @Column(name = "ema_tlsProtocol")
    public String getEmaTlsProtocol() {
        return emaTlsProtocol;
    }

    public void setEmaTlsProtocol(String emaTlsProtocol) {
        this.emaTlsProtocol = emaTlsProtocol;
    }

    @Column(name = "ema_principal", nullable = false)
    public boolean getEmaPrincipal() {
        return emaPrincipal;
    }

    public void setEmaPrincipal(boolean emaPrincipal) {
        this.emaPrincipal = emaPrincipal;
    }

    @Column(name = "ema_starttls", nullable = false)
    public boolean getEmaStarttls() {
        return emaStarttls;
    }

    public void setEmaStarttls(boolean emaStarttls) {
        this.emaStarttls = emaStarttls;
    }

    @Column(name = "ema_ssl", nullable = false)
    public boolean getEmaSsl() {
        return emaSsl;
    }

    public void setEmaSsl(boolean emaSsl) {
        this.emaSsl = emaSsl;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        EmailEntity that = (EmailEntity) o;
        return Objects.equals(emaCodigo, that.emaCodigo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(emaCodigo);
    }
}
