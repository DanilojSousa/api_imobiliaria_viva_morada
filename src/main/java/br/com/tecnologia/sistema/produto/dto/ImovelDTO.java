package br.com.tecnologia.sistema.produto.dto;

import br.com.tecnologia.sistema.acesso.dto.UsuarioDTO;
import br.com.tecnologia.sistema.acesso.model.UsuarioEntity;
import br.com.tecnologia.sistema.pessoa.dto.EnderecoDTO;
import br.com.tecnologia.sistema.pessoa.model.EnderecoEntity;
import br.com.tecnologia.sistema.produto.model.*;
import lombok.AllArgsConstructor;
import lombok.Data;


import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Data
@AllArgsConstructor
public class ImovelDTO {
    private Long imvCodigo;
    private String imvDescricao;
    private Date imvData;
    private Boolean imvAtivo;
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
    private Boolean imvMinhaCasaMinhaVida;
    private Boolean imvMobiliado;
    private LocalizacaoPraiaDTO localizacaoPraia;
    private SituacaoImovelDTO situacaoImovel;
    private NegocioDTO negocio;
    private TipoImovelDTO tipoImovel;
    private EnderecoDTO endereco;
    private UsuarioDTO usuario;
    private List<ImagensDTO> imagens;
    private List<ImagensCodigoDTO> imagensCodigo;
    private List<ProximidadeDTO> proximidade;
    private List<AreaLazerDTO> areaLazer;
    public ImovelDTO(){}
    public ImovelDTO(ImovelEntity imovel) {
        this.imvCodigo = imovel.getImvCodigo();
        this.imvDescricao = imovel.getImvDescricao();
        this.imvData = imovel.getImvData();
        this.imvAtivo = imovel.getImvAtivo();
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
        this.imvMinhaCasaMinhaVida = imovel.getImvMinhaCasaMinhaVida();
        this.imvMobiliado = imovel.getImvMobiliado();
        if(imovel.getLocalizacaoPraia() != null) {
            this.localizacaoPraia = new LocalizacaoPraiaDTO(imovel.getLocalizacaoPraia());
        }
        this.situacaoImovel = new SituacaoImovelDTO(imovel.getSituacaoImovel());
        this.negocio = new NegocioDTO(imovel.getNegocio());
        this.tipoImovel = new TipoImovelDTO(imovel.getTipoImovel());
        this.endereco = new EnderecoDTO(imovel.getEndereco());
        this.usuario = new UsuarioDTO(imovel.getUsuario());
    }

}
