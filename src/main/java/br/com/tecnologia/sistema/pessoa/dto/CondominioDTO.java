package br.com.tecnologia.sistema.pessoa.dto;

import br.com.tecnologia.sistema.pessoa.model.CondominioEntity;
import br.com.tecnologia.sistema.pessoa.model.EnderecoEntity;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CondominioDTO {

    private Long conCodigo;
    private String conDescricao;
    private EnderecoDTO endereco;

    public CondominioDTO() {
    }

    public CondominioDTO(CondominioEntity condominio) {
        this.conCodigo = condominio.getConCodigo();
        this.conDescricao = condominio.getConDescricao();
        this.endereco = new EnderecoDTO(condominio.getEndereco());
    }
}
