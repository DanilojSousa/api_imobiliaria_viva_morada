package br.com.tecnologia.sistema.pessoa.dto;

import br.com.tecnologia.sistema.pessoa.model.EstadoEntity;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class EstadoCidadeDTO {

    private Long estCodigo;
    private String estDescricao;
    private String estSigla;
    private List<CidadeDTO> cidade;

    public EstadoCidadeDTO() {
        cidade = new ArrayList<>();
    }
    public EstadoCidadeDTO(EstadoEntity estado) {
        this.cidade = new ArrayList<>();
        this.estCodigo = estado.getEstCodigo();
        this.estDescricao = estado.getEstDescricao();
        this.estSigla = estado.getEstSigla();
    }

}
