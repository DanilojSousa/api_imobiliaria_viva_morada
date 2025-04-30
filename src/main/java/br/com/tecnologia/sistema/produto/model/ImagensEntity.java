package br.com.tecnologia.sistema.produto.model;


import br.com.tecnologia.sistema.produto.dto.ImagensDTO;
import jakarta.persistence.*;
import lombok.Builder;

import java.io.Serializable;
import java.util.Base64;
import java.util.Objects;

@Entity
@Table(name = "imagens", schema = "produto")
public class ImagensEntity implements Serializable {

    private Long imgCodigo;
    private byte[] imgImagem;
    private Boolean imgPrincipal;

    public ImagensEntity() {
    }

    public ImagensEntity(ImagensDTO imagens) {
        this.imgCodigo = imagens.getImgCodigo();
        this.imgImagem = Base64.getDecoder().decode(imagens.getImgImagem());
        this.imgPrincipal = imagens.getImgPrincipal();
    }

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "imagens_seq")
    @SequenceGenerator(name = "imagens_seq", sequenceName = "produto_imagens_seq", allocationSize = 1)
    @Column(name = "img_codigo")
    public Long getImgCodigo() {
        return imgCodigo;
    }

    public void setImgCodigo(Long imgCodigo) {
        this.imgCodigo = imgCodigo;
    }
    @Column(name = "img_imagem")
    public byte[] getImgImagem() {
        return imgImagem;
    }

    public void setImgImagem(byte[] imgImagem) {
        this.imgImagem = imgImagem;
    }
    @Column(name = "img_principal")
    public Boolean getImgPrincipal() {
        return imgPrincipal;
    }

    public void setImgPrincipal(Boolean imgPrincipal) {
        this.imgPrincipal = imgPrincipal;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ImagensEntity that = (ImagensEntity) o;
        return Objects.equals(imgCodigo, that.imgCodigo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(imgCodigo);
    }
}
