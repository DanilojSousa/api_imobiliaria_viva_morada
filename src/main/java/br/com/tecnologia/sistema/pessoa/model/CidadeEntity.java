package br.com.tecnologia.sistema.pessoa.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "cidade", schema = "pessoa")
public class CidadeEntity implements Serializable {

    private Long cidCodigo;
    private String cidDescricao;
    private Integer cidCodigoIbge;
    private RegiaoCidadeEntity regiaoCidade;
    private EstadoEntity estado;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "cidade_seq")
    @SequenceGenerator(name = "cidade_seq", sequenceName = "pessoa_cidade_seq", allocationSize = 1)
    @Column(name = "cid_codigo")
    public Long getCidCodigo() {
        return cidCodigo;
    }

    public void setCidCodigo(Long cidCodigo) {
        this.cidCodigo = cidCodigo;
    }
    @Column(name = "cid_descricao")
    @NotNull
    public String getCidDescricao() {
        return cidDescricao;
    }

    public void setCidDescricao(String cidDescricao) {
        this.cidDescricao = cidDescricao;
    }

    @Column(name = "cid_codigo_ibge")
    public Integer getCidCodigoIbge() {
        return cidCodigoIbge;
    }

    public void setCidCodigoIbge(Integer cidCodigoIbge) {
        this.cidCodigoIbge = cidCodigoIbge;
    }

    @ManyToOne
    @JoinColumn(name="rec_codigo")
    public RegiaoCidadeEntity getRegiaoCidade() {
        return regiaoCidade;
    }

    public void setRegiaoCidade(RegiaoCidadeEntity regiaoCidade) {
        this.regiaoCidade = regiaoCidade;
    }

    @ManyToOne
    @JoinColumn(name="est_codigo")
    public EstadoEntity getEstado() {
        return estado;
    }

    public void setEstado(EstadoEntity estado) {
        this.estado = estado;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CidadeEntity that = (CidadeEntity) o;
        return Objects.equals(cidCodigo, that.cidCodigo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cidCodigo);
    }
}
