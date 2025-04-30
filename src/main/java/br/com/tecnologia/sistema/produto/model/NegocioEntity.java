package br.com.tecnologia.sistema.produto.model;

import jakarta.persistence.*;

import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "negocio", schema = "produto")
public class NegocioEntity implements Serializable {

    private Long ngcCodigo;
    private String ngcDescricao;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "negocio_seq")
    @SequenceGenerator(name = "negocio_seq", sequenceName = "produto_negocio_seq", allocationSize = 1)
    @Column(name = "ngc_codigo")
    public Long getNgcCodigo() {
        return ngcCodigo;
    }

    public void setNgcCodigo(Long ngcCodigo) {
        this.ngcCodigo = ngcCodigo;
    }
    @Column(name = "ngc_descricao")
    public String getNgcDescricao() {
        return ngcDescricao;
    }

    public void setNgcDescricao(String ngcDescricao) {
        this.ngcDescricao = ngcDescricao;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        NegocioEntity that = (NegocioEntity) o;
        return Objects.equals(ngcCodigo, that.ngcCodigo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ngcCodigo);
    }
}
