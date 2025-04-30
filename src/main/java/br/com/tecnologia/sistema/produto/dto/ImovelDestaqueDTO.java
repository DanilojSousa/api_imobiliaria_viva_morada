package br.com.tecnologia.sistema.produto.dto;

import br.com.tecnologia.sistema.acesso.dto.UsuarioDTO;
import br.com.tecnologia.sistema.pessoa.dto.EnderecoDTO;
import br.com.tecnologia.sistema.produto.model.ImagensEntity;
import br.com.tecnologia.sistema.produto.model.ImovelEntity;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Date;

@Data
public class ImovelDestaqueDTO {

    private Long imvCodigo;
    private String imvDescricao;
    private Date imvData;
    private Double imvValor;
    private Integer imvDormitorio;
    private Integer imvBanheiro;
    private Integer imvSuite;
    private Integer imvGaragem;
    private Integer imvSalaEstar;
    private Integer imvSalaJantar;
    private Integer imvCozinha;
    private Integer imvAreaServico;
    private Boolean imvGaragemCoberta;
    private Boolean imvBanheira;
    private Boolean imvPiscina;
    private Boolean imvHidromassagem;
    private Boolean imvOfuro;
    private Double imvAreaConstruida;
    private Double imvAreaTotal;
    private String imvObservacao;
    private Boolean imvDestaque;
    private Boolean imvEscriturado;
    private Boolean imvAverbado;
    private Boolean imvAceitaFinanciamento;
    private SituacaoImovelDTO situacaoImovel;
    private NegocioDTO negocio;
    private TipoImovelDTO tipoImovel;
    private EnderecoDTO endereco;
    private UsuarioDTO usuario;
    private ImagensDTO imagens;
    private Long imgCodigo;

    public ImovelDestaqueDTO(){}
    public ImovelDestaqueDTO(ImovelEntity imovel, ImagensEntity imagens) {
        this.imvCodigo = imovel.getImvCodigo();
        this.imvDescricao = imovel.getImvDescricao();
        this.imvData = imovel.getImvData();
        this.imvDormitorio = imovel.getImvDormitorio();
        this.imvValor = imovel.getImvValor();
        this.imvBanheiro = imovel.getImvBanheiro();
        this.imvSuite = imovel.getImvSuite();
        this.imvGaragem = imovel.getImvGaragem();
        this.imvSalaEstar = imovel.getImvSalaEstar();
        this.imvSalaJantar = imovel.getImvSalaJantar();
        this.imvCozinha = imovel.getImvCozinha();
        this.imvAreaServico = imovel.getImvAreaServico();
        this.imvGaragemCoberta = imovel.getImvGaragemCoberta();
        this.imvBanheira = imovel.getImvBanheira();
        this.imvHidromassagem = imovel.getImvHidromassagem();
        this.imvOfuro = imovel.getImvOfuro();
        this.imvPiscina = imovel.getImvPiscina();
        this.imvObservacao = imovel.getImvObservacao();
        this.imvAreaConstruida = imovel.getImvAreaConstruida();
        this.imvAreaTotal = imovel.getImvAreaTotal();
        this.imvDestaque = imovel.getImvDestaque();
        this.imvAverbado = imovel.getImvAverbado();
        this.imvEscriturado = imovel.getImvEscriturado();
        this.imvAceitaFinanciamento = imovel.getImvAceitaFinanciamento();
        this.situacaoImovel = new SituacaoImovelDTO(imovel.getSituacaoImovel());
        this.negocio = new NegocioDTO(imovel.getNegocio());
        this.tipoImovel = new TipoImovelDTO(imovel.getTipoImovel());
        this.endereco = new EnderecoDTO(imovel.getEndereco());
        this.usuario = new UsuarioDTO(imovel.getUsuario());
        this.imagens = new ImagensDTO(imagens);
    }
    public ImovelDestaqueDTO(ImovelEntity imovel, Long imgCodigo) {
        this.imvCodigo = imovel.getImvCodigo();
        this.imvDescricao = imovel.getImvDescricao();
        this.imvData = imovel.getImvData();
        this.imvDormitorio = imovel.getImvDormitorio();
        this.imvValor = imovel.getImvValor();
        this.imvBanheiro = imovel.getImvBanheiro();
        this.imvSuite = imovel.getImvSuite();
        this.imvGaragem = imovel.getImvGaragem();
        this.imvSalaEstar = imovel.getImvSalaEstar();
        this.imvSalaJantar = imovel.getImvSalaJantar();
        this.imvCozinha = imovel.getImvCozinha();
        this.imvAreaServico = imovel.getImvAreaServico();
        this.imvGaragemCoberta = imovel.getImvGaragemCoberta();
        this.imvBanheira = imovel.getImvBanheira();
        this.imvHidromassagem = imovel.getImvHidromassagem();
        this.imvOfuro = imovel.getImvOfuro();
        this.imvPiscina = imovel.getImvPiscina();
        this.imvObservacao = imovel.getImvObservacao();
        this.imvAreaConstruida = imovel.getImvAreaConstruida();
        this.imvAreaTotal = imovel.getImvAreaTotal();
        this.imvDestaque = imovel.getImvDestaque();
        this.imvAverbado = imovel.getImvAverbado();
        this.imvEscriturado = imovel.getImvEscriturado();
        this.imvAceitaFinanciamento = imovel.getImvAceitaFinanciamento();
        this.situacaoImovel = new SituacaoImovelDTO(imovel.getSituacaoImovel());
        this.negocio = new NegocioDTO(imovel.getNegocio());
        this.tipoImovel = new TipoImovelDTO(imovel.getTipoImovel());
        this.endereco = new EnderecoDTO(imovel.getEndereco());
        this.usuario = new UsuarioDTO(imovel.getUsuario());
        this.imgCodigo = imgCodigo;
    }
}
