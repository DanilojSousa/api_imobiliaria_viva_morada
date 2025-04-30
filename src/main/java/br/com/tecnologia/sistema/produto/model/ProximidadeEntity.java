package br.com.tecnologia.sistema.produto.model;

import jakarta.persistence.*;

import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "proximidade", schema = "produto")
public class ProximidadeEntity implements Serializable {

    private Long prxCodigo;
    private String prxDescricao;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "proximidade_seq")
    @SequenceGenerator(name = "proximidade_seq", sequenceName = "produto_proximidade_seq", allocationSize = 1)
    @Column(name = "prx_codigo")
    public Long getPrxCodigo() {
        return prxCodigo;
    }
    public void setPrxCodigo(Long prxCodigo) {
        this.prxCodigo = prxCodigo;
    }
    @Column(name = "prx_descricao")
    public String getPrxDescricao() {
        return prxDescricao;
    }
    public void setPrxDescricao(String prxDescricao) {
        this.prxDescricao = prxDescricao;
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ProximidadeEntity that = (ProximidadeEntity) o;
        return Objects.equals(prxCodigo, that.prxCodigo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(prxCodigo);
    }
}
