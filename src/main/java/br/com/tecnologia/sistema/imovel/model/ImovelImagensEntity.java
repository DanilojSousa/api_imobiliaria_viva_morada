package br.com.tecnologia.sistema.imovel.model;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "imovel_imagens", schema = "imovel")
public class ImovelImagensEntity implements Serializable {

    private Long imiCodigo;
    private byte[] imiImagem;
    private ImovelEntity imovel;
    private Boolean imiPrincipal;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "imovel_imagens_seq")
    @SequenceGenerator(name = "imovel_imagens_seq", sequenceName = "produto_imovel_imagens_seq", allocationSize = 1)
    @Column(name = "imi_codigo")
    public Long getImiCodigo() {
        return imiCodigo;
    }
    public void setImiCodigo(Long imiCodigo) {
        this.imiCodigo = imiCodigo;
    }
    @Column(name = "imi_imagem")
    public byte[] getImiImagem() {
        return imiImagem;
    }

    public void setImiImagem(byte[] imiImagem) {
        this.imiImagem = imiImagem;
    }

    @ManyToOne
    @JoinColumn(name="imv_codigo")
    public ImovelEntity getImovel() {
        return imovel;
    }

    public void setImovel(ImovelEntity imovel) {
        this.imovel = imovel;
    }

    @Column(name = "imi_principal", nullable = false)
    public Boolean isImiPrincipal() {
        return imiPrincipal;
    }

    public void setImiPrincipal(Boolean imiPrincipal) {
        this.imiPrincipal = imiPrincipal;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ImovelImagensEntity that = (ImovelImagensEntity) o;
        return Objects.equals(imiCodigo, that.imiCodigo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(imiCodigo);
    }
}
