package br.com.tecnologia.sistema.pessoa.model;

import jakarta.persistence.*;

import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "condominio", schema = "pessoa")
public class CondominioEntity implements Serializable {
    private Long conCodigo;
    private String conDescricao;
    private EnderecoEntity endereco;

    public CondominioEntity() {
        endereco = new EnderecoEntity();
    }
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "condominio_seq")
    @SequenceGenerator(name = "condominio_seq", sequenceName = "pessoa_condominio_seq", allocationSize = 1)
    @Column(name = "con_codigo")
    public Long getConCodigo() {
        return conCodigo;
    }

    public void setConCodigo(Long conCodigo) {
        this.conCodigo = conCodigo;
    }
    @Column(name = "con_descricao")
    public String getConDescricao() {
        return conDescricao;
    }

    public void setConDescricao(String conDescricao) {
        this.conDescricao = conDescricao;
    }
    @ManyToOne
    @JoinColumn(name="end_codigo")
    public EnderecoEntity getEndereco() {
        return endereco;
    }
    public void setEndereco(EnderecoEntity endereco) {
        this.endereco = endereco;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CondominioEntity that = (CondominioEntity) o;
        return Objects.equals(conCodigo, that.conCodigo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(conCodigo);
    }
}
