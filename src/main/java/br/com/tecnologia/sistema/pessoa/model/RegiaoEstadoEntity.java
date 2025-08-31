package br.com.tecnologia.sistema.pessoa.model;

import jakarta.persistence.*;

import java.util.Objects;

@Entity
@Table(name = "regiao_estado", schema = "pessoa")
public class RegiaoEstadoEntity {
    private Long reeCodigo;
    private String reeDescricao;
    private Integer reeCodigoIbge;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "regiao_estado_seq")
    @SequenceGenerator(name = "regiao_estado_seq", sequenceName = "pessoa_regiao_estado_seq", allocationSize = 1)
    @Column(name = "ree_codigo")
    public Long getReeCodigo() {
        return reeCodigo;
    }

    public void setReeCodigo(Long reeCodigo) {
        this.reeCodigo = reeCodigo;
    }

    @Column(name = "ree_descricao")
    public String getReeDescricao() {
        return reeDescricao;
    }

    public void setReeDescricao(String reeDescricao) {
        this.reeDescricao = reeDescricao;
    }

    @Column(name = "ree_codigo_ibge")
    public Integer getReeCodigoIbge() {
        return reeCodigoIbge;
    }

    public void setReeCodigoIbge(Integer reeCodigoIbge) {
        this.reeCodigoIbge = reeCodigoIbge;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        RegiaoEstadoEntity that = (RegiaoEstadoEntity) o;
        return Objects.equals(reeCodigo, that.reeCodigo);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(reeCodigo);
    }
}
