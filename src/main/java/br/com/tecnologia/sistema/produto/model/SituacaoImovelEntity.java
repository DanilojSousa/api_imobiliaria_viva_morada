package br.com.tecnologia.sistema.produto.model;

import jakarta.persistence.*;

import java.io.Serializable;

@Entity
@Table(name = "situacao_imovel", schema = "produto")
public class SituacaoImovelEntity implements Serializable {

    private Long stiCodigo;
    private String stiDescricao;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "situacao_imovel_seq")
    @SequenceGenerator(name = "situacao_imovel_seq", sequenceName = "produto_situacao_imovel_seq", allocationSize = 1)
    @Column(name = "sti_codigo")
    public Long getStiCodigo() {
        return stiCodigo;
    }
    public void setStiCodigo(Long stiCodigo) {
        this.stiCodigo = stiCodigo;
    }
    @Column(name = "sti_descricao")
    public String getStiDescricao() {
        return stiDescricao;
    }

    public void setStiDescricao(String stiDescricao) {
        this.stiDescricao = stiDescricao;
    }
}
