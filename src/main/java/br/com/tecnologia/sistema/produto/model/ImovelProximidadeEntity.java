package br.com.tecnologia.sistema.produto.model;

import jakarta.persistence.*;

import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "imovel_proximidade", schema = "produto")
public class ImovelProximidadeEntity implements Serializable {

    private Long impCodigo;
    private ProximidadeEntity proximidade;
    private ImovelEntity imovel;

    public ImovelProximidadeEntity() {
        imovel = new ImovelEntity();
        proximidade = new ProximidadeEntity();
    }
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "imovel_proximidade_seq")
    @SequenceGenerator(name = "imovel_proximidade_seq", sequenceName = "produto_imovel_proximidade_seq", allocationSize = 1)
    @Column(name = "imp_codigo")
    public Long getImpCodigo() {
        return impCodigo;
    }

    public void setImpCodigo(Long impCodigo) {
        this.impCodigo = impCodigo;
    }

    @ManyToOne
    @JoinColumn(name="prx_codigo")
    public ProximidadeEntity getProximidade() {
        return proximidade;
    }
    public void setProximidade(ProximidadeEntity proximidade) {
        this.proximidade = proximidade;
    }
    @ManyToOne
    @JoinColumn(name="imv_codigo")
    public ImovelEntity getImovel() {
        return imovel;
    }

    public void setImovel(ImovelEntity imovel) {
        this.imovel = imovel;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ImovelProximidadeEntity that = (ImovelProximidadeEntity) o;
        return Objects.equals(impCodigo, that.impCodigo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(impCodigo);
    }
}
