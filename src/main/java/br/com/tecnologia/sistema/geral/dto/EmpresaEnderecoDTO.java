package br.com.tecnologia.sistema.geral.dto;

import br.com.tecnologia.sistema.pessoa.model.ContatoEntity;
import br.com.tecnologia.sistema.pessoa.model.EmailEntity;
import br.com.tecnologia.sistema.pessoa.model.EnderecoEntity;
import lombok.Data;

@Data
public class EmpresaEnderecoDTO {
    private String endDescricao;
    private String endNumero;
    private String cidDescricao;
    private String estSigla;
    private String cntTelefone;
    private String cntWhatsapp;
    private String emaEmail;

    public EmpresaEnderecoDTO(EnderecoEntity endereco, ContatoEntity contato, EmailEntity email) {
        this.endDescricao = endereco.getEndEndereco();
        this.endNumero = endereco.getEndNumero();
        this.cidDescricao = endereco.getCidade().getCidDescricao();
        this.estSigla = endereco.getCidade().getEstado().getEstSigla();
        this.cntTelefone = contato.getCntTelefone();
        this.cntWhatsapp = contato.getCntWhatsapp();
        this.emaEmail = email.getEmaEmail();
    }
}
