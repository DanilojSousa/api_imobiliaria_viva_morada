package br.com.tecnologia.sistema.imovel.model;

import br.com.tecnologia.sistema.acesso.model.UsuarioEntity;
import br.com.tecnologia.sistema.pessoa.model.EnderecoEntity;
import jakarta.persistence.*;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

@Entity
@Table(name = "imovel", schema = "imovel")
public class ImovelEntity implements Serializable {

    private Long imvCodigo;
    private String imvDescricao;
    private Date imvData;
    private boolean imvAtivo;
    private Double imvValor;
    private Integer imvDormitorio;
    private Integer imvBanheiro;
    private Integer imvSuite;
    private Integer imvGaragem;
    private Integer imvSalaEstar;
    private Integer imvSalaJantar;
    private Integer imvCozinha;
    private Integer imvAreaServico;
    private boolean imvGaragemCoberta;
    private boolean imvBanheira;
    private boolean imvPiscina;
    private boolean imvHidromassagem;
    private boolean imvOfuro;
    private Double imvAreaConstruida;
    private Double imvAreaTotal;
    private String imvObservacao;
    private boolean imvDestaque;
    private boolean imvEscriturado;
    private boolean imvAverbado;
    private boolean imvAceitaFinanciamento;
    private boolean imvMinhaCasaMinhaVida;
    private boolean imvMobiliado;
    private LocalizacaoPraiaEntity localizacaoPraia;
    private SituacaoImovelEntity situacaoImovel;
    private NegocioEntity negocio;
    private TipoImovelEntity tipoImovel;
    private EnderecoEntity endereco;
    private UsuarioEntity usuario;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "imovel_seq")
    @SequenceGenerator(name = "imovel_seq", sequenceName = "produto_imovel_seq", allocationSize = 1)
    @Column(name = "imv_codigo")
    public Long getImvCodigo() {
        return imvCodigo;
    }

    public void setImvCodigo(Long imvCodigo) {
        this.imvCodigo = imvCodigo;
    }
    @Column(name = "imv_descricao")
    public String getImvDescricao() {
        return imvDescricao;
    }

    public void setImvDescricao(String imvDescricao) {
        this.imvDescricao = imvDescricao;
    }

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "imv_data")
    public Date getImvData() {
        return imvData;
    }

    public void setImvData(Date imvData) {
        this.imvData = imvData;
    }
    @Column(name = "imv_ativo", nullable = false)
    public boolean getImvAtivo() {
        return imvAtivo;
    }

    public void setImvAtivo(boolean imvAtivo) {
        this.imvAtivo = imvAtivo;
    }

    @Column(name = "imv_valor")
    public Double getImvValor() {
        return imvValor;
    }

    public void setImvValor(Double imvValor) {
        this.imvValor = imvValor;
    }
    @Column(name = "imv_dormitorio")
    public Integer getImvDormitorio() {
        return imvDormitorio;
    }

    public void setImvDormitorio(Integer imvDormitorio) {
        this.imvDormitorio = imvDormitorio;
    }
    @Column(name = "imv_banheiro")
    public Integer getImvBanheiro() {
        return imvBanheiro;
    }

    public void setImvBanheiro(Integer imvBanheiro) {
        this.imvBanheiro = imvBanheiro;
    }
    @Column(name = "imv_suite")
    public Integer getImvSuite() {
        return imvSuite;
    }

    public void setImvSuite(Integer imvSuite) {
        this.imvSuite = imvSuite;
    }
    @Column(name = "imv_garagem")
    public Integer getImvGaragem() {
        return imvGaragem;
    }

    public void setImvGaragem(Integer imvGaragem) {
        this.imvGaragem = imvGaragem;
    }
    @Column(name = "imv_sala_estar")
    public Integer getImvSalaEstar() {
        return imvSalaEstar;
    }

    public void setImvSalaEstar(Integer imvSalaEstar) {
        this.imvSalaEstar = imvSalaEstar;
    }
    @Column(name = "imv_sala_jantar")
    public Integer getImvSalaJantar() {
        return imvSalaJantar;
    }

    public void setImvSalaJantar(Integer imvSalaJantar) {
        this.imvSalaJantar = imvSalaJantar;
    }
    @Column(name = "imv_cozinha")
    public Integer getImvCozinha() {
        return imvCozinha;
    }

    public void setImvCozinha(Integer imvCozinha) {
        this.imvCozinha = imvCozinha;
    }
    @Column(name = "imv_area_servico")
    public Integer getImvAreaServico() {
        return imvAreaServico;
    }

    public void setImvAreaServico(Integer imvAreaServico) {
        this.imvAreaServico = imvAreaServico;
    }

    @Column(name = "imv_garagem_coberta", nullable = false)
    public boolean getImvGaragemCoberta() {
        return imvGaragemCoberta;
    }
    public void setImvGaragemCoberta(boolean imvGaragemCoberta) {
        this.imvGaragemCoberta = imvGaragemCoberta;
    }
    @Column(name = "imv_banheira", nullable = false)
    public boolean getImvBanheira() {
        return imvBanheira;
    }

    public void setImvBanheira(boolean imvBanheira) {
        this.imvBanheira = imvBanheira;
    }
    @Column(name = "imv_piscina", nullable = false)
    public boolean getImvPiscina() {
        return imvPiscina;
    }

    public void setImvPiscina(boolean imvPiscina) {
        this.imvPiscina = imvPiscina;
    }
    @Column(name = "imv_hidromassagem", nullable = false)
    public boolean getImvHidromassagem() {
        return imvHidromassagem;
    }

    public void setImvHidromassagem(boolean imvHidromassagem) {
        this.imvHidromassagem = imvHidromassagem;
    }
    @Column(name = "imv_ofuro", nullable = false)
    public boolean getImvOfuro() {
        return imvOfuro;
    }

    public void setImvOfuro(boolean imvOfuro) {
        this.imvOfuro = imvOfuro;
    }

    @Column(name = "imv_area_construida")
    public Double getImvAreaConstruida() {
        return imvAreaConstruida;
    }

    public void setImvAreaConstruida(Double imvAreaConstruida) {
        this.imvAreaConstruida = imvAreaConstruida;
    }
    @Column(name = "imv_area_total")
    public Double getImvAreaTotal() {
        return imvAreaTotal;
    }

    public void setImvAreaTotal(Double imvAreaTotal) {
        this.imvAreaTotal = imvAreaTotal;
    }

    @Column(name = "imv_observacao", columnDefinition = "TEXT")
    public String getImvObservacao() {
        return imvObservacao;
    }

    public void setImvObservacao(String imvObservacao) {
        this.imvObservacao = imvObservacao;
    }
    @Column(name = "imv_destaque", nullable = false)
    public boolean getImvDestaque() {
        return imvDestaque;
    }

    public void setImvDestaque(boolean imvDestaque) {
        this.imvDestaque = imvDestaque;
    }
    @Column(name = "imv_escriturado", nullable = false)
    public boolean getImvEscriturado() {
        return imvEscriturado;
    }

    public void setImvEscriturado(boolean imvEscriturado) {
        this.imvEscriturado = imvEscriturado;
    }
    @Column(name = "imv_averbado", nullable = false)
    public boolean getImvAverbado() {
        return imvAverbado;
    }

    public void setImvAverbado(boolean imvAverbado) {
        this.imvAverbado = imvAverbado;
    }
    @Column(name = "imv_aceita_financiamento", nullable = false)
    public boolean getImvAceitaFinanciamento() {
        return imvAceitaFinanciamento;
    }

    public void setImvAceitaFinanciamento(boolean imvAceitaFinanciamento) {
        this.imvAceitaFinanciamento = imvAceitaFinanciamento;
    }
    @Column(name = "imv_minha_casa_minha_vida", nullable = false)
    public boolean getImvMinhaCasaMinhaVida() {
        return imvMinhaCasaMinhaVida;
    }
    public void setImvMinhaCasaMinhaVida(boolean imvMinhaCasaMinhaVida) {
        this.imvMinhaCasaMinhaVida = imvMinhaCasaMinhaVida;
    }
    @Column(name = "imv_mobiliado", nullable = false)
    public boolean getImvMobiliado() {
        return imvMobiliado;
    }
    public void setImvMobiliado(boolean imvMobiliado) {
        this.imvMobiliado = imvMobiliado;
    }
    @ManyToOne
    @JoinColumn(name="lcp_codigo")
    public LocalizacaoPraiaEntity getLocalizacaoPraia() {
        return localizacaoPraia;
    }
    public void setLocalizacaoPraia(LocalizacaoPraiaEntity localizacaoPraia) {
        this.localizacaoPraia = localizacaoPraia;
    }
    @ManyToOne
    @JoinColumn(name="sti_codigo")
    public SituacaoImovelEntity getSituacaoImovel() {
        return situacaoImovel;
    }
    public void setSituacaoImovel(SituacaoImovelEntity situacaoImovel) {
        this.situacaoImovel = situacaoImovel;
    }
    @ManyToOne
    @JoinColumn(name="ngc_codigo")
    public NegocioEntity getNegocio() {
        return negocio;
    }

    public void setNegocio(NegocioEntity negocio) {
        this.negocio = negocio;
    }
    @ManyToOne
    @JoinColumn(name="tpi_codigo")
    public TipoImovelEntity getTipoImovel() {
        return tipoImovel;
    }

    public void setTipoImovel(TipoImovelEntity tipoImovel) {
        this.tipoImovel = tipoImovel;
    }
    @ManyToOne
    @JoinColumn(name="end_codigo")
    public EnderecoEntity getEndereco() {
        return endereco;
    }

    public void setEndereco(EnderecoEntity endereco) {
        this.endereco = endereco;
    }
    @ManyToOne
    @JoinColumn(name="usr_codigo")
    public UsuarioEntity getUsuario() {
        return usuario;
    }

    public void setUsuario(UsuarioEntity usuario) {
        this.usuario = usuario;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ImovelEntity that = (ImovelEntity) o;
        return Objects.equals(imvCodigo, that.imvCodigo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(imvCodigo);
    }
}
