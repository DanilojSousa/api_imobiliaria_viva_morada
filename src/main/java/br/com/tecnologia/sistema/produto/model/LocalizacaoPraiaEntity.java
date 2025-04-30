package br.com.tecnologia.sistema.produto.model;

import jakarta.persistence.*;

import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "localizacao_praia", schema = "produto")
public class LocalizacaoPraiaEntity implements Serializable {

    private Long lcpCodigo;
    private String lcpDescricao;

    public LocalizacaoPraiaEntity() {
    }

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "localizacao_praia_seq")
    @SequenceGenerator(name = "localizacao_praia_seq", sequenceName = "produto_localizacao_praia_seq", allocationSize = 1)
    @Column(name = "lcp_codigo")
    public Long getLcpCodigo() {
        return lcpCodigo;
    }
    public void setLcpCodigo(Long lcpCodigo) {
        this.lcpCodigo = lcpCodigo;
    }
    @Column(name = "lcp_descricao")
    public String getLcpDescricao() {
        return lcpDescricao;
    }
    public void setLcpDescricao(String lcpDescricao) {
        this.lcpDescricao = lcpDescricao;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        LocalizacaoPraiaEntity that = (LocalizacaoPraiaEntity) o;
        return Objects.equals(lcpCodigo, that.lcpCodigo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(lcpCodigo);
    }
}
