package br.com.tecnologia.sistema.imovel.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "area_lazer", schema = "imovel")
public class AreaLazerEntity implements Serializable {

    private Long arlCodigo;
    private String arlDescricao;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "area_lazer_seq")
    @SequenceGenerator(name = "area_lazer_seq", sequenceName = "produto_area_lazer_seq", allocationSize = 1)
    @Column(name = "arl_codigo")
    public Long getArlCodigo() {
        return arlCodigo;
    }

    public void setArlCodigo(Long arlCodigo) {
        this.arlCodigo = arlCodigo;
    }
    @Column(name = "arl_descricao")
    public String getArlDescricao() {
        return arlDescricao;
    }

    public void setArlDescricao(String arlDescricao) {
        this.arlDescricao = arlDescricao;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        AreaLazerEntity that = (AreaLazerEntity) o;
        return Objects.equals(arlCodigo, that.arlCodigo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(arlCodigo);
    }
}
