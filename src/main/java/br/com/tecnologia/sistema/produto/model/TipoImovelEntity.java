package br.com.tecnologia.sistema.produto.model;

import jakarta.persistence.*;
import lombok.Builder;

import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "tipo_imovel", schema = "produto")
public class TipoImovelEntity implements Serializable {

    private Long tpiCodigo;
    private String tpiDescricao;

    public TipoImovelEntity() {
    }
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "tipo_imovel_seq")
    @SequenceGenerator(name = "tipo_imovel_seq", sequenceName = "produto_tipo_imovel_seq", allocationSize = 1)
    @Column(name = "tpi_codigo")
    public Long getTpiCodigo() {
        return tpiCodigo;
    }

    public void setTpiCodigo(Long tpiCodigo) {
        this.tpiCodigo = tpiCodigo;
    }
    @Column(name = "tpi_descricao")
    public String getTpiDescricao() {
        return tpiDescricao;
    }

    public void setTpiDescricao(String tpiDescricao) {
        this.tpiDescricao = tpiDescricao;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TipoImovelEntity that = (TipoImovelEntity) o;
        return Objects.equals(tpiCodigo, that.tpiCodigo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(tpiCodigo);
    }
}
