package br.com.tecnologia.sistema.produto.model;

import jakarta.persistence.*;

import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "imovel_area_lazer", schema = "produto")
public class ImovelAreaLazerEntity implements Serializable{
    private Long ialCodigo;
    private AreaLazerEntity areaLazer;
    private ImovelEntity imovel;

    public ImovelAreaLazerEntity() {
        imovel = new ImovelEntity();
        areaLazer = new AreaLazerEntity();
    }
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "imovel_area_lazer_seq")
    @SequenceGenerator(name = "imovel_area_lazer_seq", sequenceName = "produto_imovel_area_lazer_seq", allocationSize = 1)
    @Column(name = "ial_codigo")
    public Long getIalCodigo() {
        return ialCodigo;
    }

    public void setIalCodigo(Long ialCodigo) {
        this.ialCodigo = ialCodigo;
    }
    @ManyToOne
    @JoinColumn(name="arl_codigo")
    public AreaLazerEntity getAreaLazer() {
        return areaLazer;
    }

    public void setAreaLazer(AreaLazerEntity areaLazer) {
        this.areaLazer = areaLazer;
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
        ImovelAreaLazerEntity that = (ImovelAreaLazerEntity) o;
        return Objects.equals(ialCodigo, that.ialCodigo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ialCodigo);
    }
}
