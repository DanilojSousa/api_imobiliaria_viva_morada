package br.com.tecnologia.sistema.pessoa.model;

import jakarta.persistence.*;

import java.util.Objects;

@Entity
@Table(name = "regiao_cidade", schema = "pessoa")
public class RegiaoCidadeEntity {
    private Long recCodigo;
    private String recDescricao;
    private Integer recCodigoIbge;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "regiao_cidade_seq")
    @SequenceGenerator(name = "regiao_cidade_seq", sequenceName = "pessoa_regiao_cidade_seq", allocationSize = 1)
    @Column(name = "rec_codigo")
    public Long getRecCodigo() {
        return recCodigo;
    }

    public void setRecCodigo(Long recCodigo) {
        this.recCodigo = recCodigo;
    }
    @Column(name = "rec_descricao")
    public String getRecDescricao() {
        return recDescricao;
    }

    public void setRecDescricao(String recDescricao) {
        this.recDescricao = recDescricao;
    }
    @Column(name = "rec_codigo_ibge")
    public Integer getRecCodigoIbge() {
        return recCodigoIbge;
    }

    public void setRecCodigoIbge(Integer recCodigoIbge) {
        this.recCodigoIbge = recCodigoIbge;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        RegiaoCidadeEntity that = (RegiaoCidadeEntity) o;
        return Objects.equals(recCodigo, that.recCodigo);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(recCodigo);
    }
}
