package br.com.tecnologia.sistema.imovel.dto;

import br.com.tecnologia.sistema.acesso.dto.UsuarioDTO;
import br.com.tecnologia.sistema.pessoa.dto.EnderecoDTO;
import br.com.tecnologia.sistema.imovel.model.ImovelEntity;
import lombok.Data;

@Data
public class ImovelCardDTO {

    private Long imvCodigo;
    private String imvDescricao;
    private Double imvValor;
    private Integer imvDormitorio;
    private Integer imvSuite;
    private Integer imvGaragem;
    private Double imvAreaTotal;
    private String imvObservacao;
    private String stiDescricao;
    private String ngcDescricao;
    private String tpiDescricao;
    private String endBairro;
    private String cidDescricao;
    private Long usrCodigo;
    private String usrNome;
    private String usrCreci;
    private String role;
    private Long imgCodigo;

    public ImovelCardDTO(){}
    public ImovelCardDTO(ImovelEntity imovel, Long imgCodigo) {
        this.imvCodigo = imovel.getImvCodigo();
        this.imvDescricao = imovel.getImvDescricao();
        this.imvDormitorio = imovel.getImvDormitorio();
        this.imvValor = imovel.getImvValor();
        this.imvSuite = imovel.getImvSuite();
        this.imvGaragem = imovel.getImvGaragem();
        this.imvObservacao = imovel.getImvObservacao();
        this.imvAreaTotal = imovel.getImvAreaTotal();
        this.stiDescricao = imovel.getSituacaoImovel().getStiDescricao();
        this.ngcDescricao = imovel.getNegocio().getNgcDescricao();
        this.tpiDescricao = imovel.getTipoImovel().getTpiDescricao();
        this.endBairro = imovel.getEndereco().getEndBairro();
        this.cidDescricao = imovel.getEndereco().getCidade().getCidDescricao();
        this.usrCodigo = imovel.getUsuario().getUsrCodigo();
        this.usrNome = imovel.getUsuario().getUsrNome();
        this.usrCreci = imovel.getUsuario().getUsrCreci();
        this.role = imovel.getUsuario().getRole().name();
        this.imgCodigo = imgCodigo;
    }
}
