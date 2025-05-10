package br.com.tecnologia.sistema.imovel.service;

import br.com.tecnologia.sistema.acesso.service.UsuarioService;
import br.com.tecnologia.sistema.pessoa.service.CidadeService;
import br.com.tecnologia.sistema.pessoa.service.EnderecoService;
import br.com.tecnologia.sistema.imovel.dto.*;
import br.com.tecnologia.sistema.imovel.model.*;
import br.com.tecnologia.sistema.imovel.repository.ImovelRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class ImovelService {

    @Autowired
    private ImovelRepository dao;
    @Autowired
    private ImagensService imagensService;
    @Autowired
    private ImovelImagensService imovelImagensService;
    @Autowired
    private TipoImovelService tipoImovelService;
    @Autowired
    private NegocioService negocioService;
    @Autowired
    private UsuarioService usuarioService;
    @Autowired
    private EnderecoService enderecoService;
    @Autowired
    private SituacaoImovelService situacaoImovelService;
    @Autowired
    private LocalizacaoPraiaService localizacaoPraiaService;
    @Autowired
    private CidadeService cidadeService;
    @Autowired
    private ProximidadeService proximidadeService;
    @Autowired
    private AreaLazerService areaLazerService;
    @Autowired
    private ImovelAreaLazerService imovelAreaLazerService;
    @Autowired
    private ImovelProximidadeService imovelProximidadeService;

    @Transactional
    public ImovelDTO salvar(ImovelDTO imovelDTO) {
        boolean edicao = imovelDTO.getImvCodigo() != null;
        ImovelEntity imovel = new ImovelEntity();
        if(imovelDTO.getImvCodigo() != null){
            imovel.setImvCodigo(imovelDTO.getImvCodigo());
        }
        imovel.setImvDescricao(imovelDTO.getImvDescricao());
        imovel.setImvData(new Date());
        imovel.setImvValor(imovelDTO.getImvValor());
        imovel.setImvObservacao(imovelDTO.getImvObservacao());
        imovel.setImvOfuro(imovelDTO.getImvOfuro());
        imovel.setImvBanheira(imovelDTO.getImvBanheira());
        imovel.setImvHidromassagem(imovelDTO.getImvHidromassagem());
        imovel.setImvGaragem(imovelDTO.getImvGaragem());
        imovel.setImvPiscina(imovelDTO.getImvPiscina());
        imovel.setImvAreaConstruida(imovelDTO.getImvAreaConstruida());
        imovel.setImvAreaTotal(imovelDTO.getImvAreaTotal());
        imovel.setImvSuite(imovelDTO.getImvSuite());
        imovel.setImvAtivo(imovelDTO.getImvAtivo());
        imovel.setImvDestaque(imovelDTO.getImvDestaque());
        imovel.setImvBanheiro(imovelDTO.getImvBanheiro());
        imovel.setImvGaragemCoberta(imovelDTO.getImvGaragemCoberta());
        imovel.setImvDormitorio(imovelDTO.getImvDormitorio());
        imovel.setImvSalaJantar(imovelDTO.getImvSalaJantar());
        imovel.setImvCozinha(imovelDTO.getImvCozinha());
        imovel.setImvAreaServico(imovelDTO.getImvAreaServico());
        imovel.setImvSalaEstar(imovelDTO.getImvSalaEstar());
        imovel.setImvAverbado(imovelDTO.getImvAverbado());
        imovel.setImvEscriturado(imovelDTO.getImvEscriturado());
        imovel.setImvAceitaFinanciamento(imovelDTO.getImvAceitaFinanciamento());
        imovel.setImvMinhaCasaMinhaVida(imovelDTO.getImvMinhaCasaMinhaVida());
        imovel.setImvMobiliado(imovelDTO.getImvMobiliado());
        if(imovelDTO.getLocalizacaoPraia() != null && imovelDTO.getLocalizacaoPraia().getLcpCodigo() != null){
            imovel.setLocalizacaoPraia(localizacaoPraiaService.getById(imovelDTO.getLocalizacaoPraia().getLcpCodigo()));
        }else{
            imovel.setLocalizacaoPraia(null);
        }
        imovel.setSituacaoImovel(situacaoImovelService.getById(imovelDTO.getSituacaoImovel().getStiCodigo()));
        imovel.setTipoImovel(tipoImovelService.getById(imovelDTO.getTipoImovel().getTpiCodigo()));
        imovel.setNegocio(negocioService.getById(imovelDTO.getNegocio().getNgcCodigo()));
        imovel.setUsuario(usuarioService.getById(imovelDTO.getUsuario().getUsrCodigo()));
        imovel.setEndereco(enderecoService.getById(imovelDTO.getEndereco().getEndCodigo()));

        ImovelEntity imovelRetorno = dao.save(imovel);
        List<ImagensEntity> imagens;
        imagensService.deletarPorimvCodigo(imovelDTO.getImvCodigo());
        imovelDTO.getImagens().forEach(img ->{
            if(img.getImgCodigo() != null){
                imovelImagensService.deletar(img.getImgCodigo());
                imagensService.deletar(img.getImgCodigo());
            }
            imagensService.salvarImagens(img, imovelRetorno);
        });

        if(imovelDTO.getAreaLazer() != null && !imovelDTO.getAreaLazer().isEmpty()){
            salvaImovelCondominio(imovelDTO.getAreaLazer(), imovelRetorno);
        }
        if(imovelDTO.getProximidade() != null && !imovelDTO.getProximidade().isEmpty()){
            salvaImovelProximidade(imovelDTO.getProximidade(), imovelRetorno);
        }
        return getById(imovelRetorno.getImvCodigo());
    }

    public void salvaImovelCondominio(List<AreaLazerDTO> listaAreaLazerDTO, ImovelEntity imovel){
        for (AreaLazerDTO areaLazer: listaAreaLazerDTO) {
            imovelAreaLazerService.salvar(areaLazerService.getById(areaLazer.getArlCodigo()), imovel);
        }
    }
    public void salvaImovelProximidade(List<ProximidadeDTO> listaProximidade, ImovelEntity imovel){
        for (ProximidadeDTO proximidade: listaProximidade) {
            imovelProximidadeService.salvar(proximidadeService.getById(proximidade.getPrxCodigo()), imovel);
        }
    }

//    public List<ImovelCardDTO> getAllDestaque(PaginacaoDTO page) {
//        Pageable pageable = PageRequest.of(page.getPage(), page.getSize());
//        return dao.getAllOportunidade(pageable).stream().toList();
//    }
    public List<ImovelCardDTO> getAllLancamento(PaginacaoDTO page){
        Pageable pageable = PageRequest.of(page.getPage(), page.getSize());
        return dao.getAllLancamento(pageable).stream().toList();
    }
    public Page<ImovelDTO> getAllFilter(PesquisaFiltradaImovelDTO pesquisaFiltradaImovelDTO){
        if (pesquisaFiltradaImovelDTO.getConCodigo() == null || pesquisaFiltradaImovelDTO.getConCodigo().isEmpty()) {
            pesquisaFiltradaImovelDTO.setConCodigo(null);
        }
        if (pesquisaFiltradaImovelDTO.getEndCodigo() == null || pesquisaFiltradaImovelDTO.getEndCodigo().isEmpty()) {
            pesquisaFiltradaImovelDTO.setEndCodigo(null);
        }

        Page<ImovelDTO> listaImovel = switch (pesquisaFiltradaImovelDTO.getOrdenar()) {
            case "valor asc" -> filterOrdenarValorAsc(pesquisaFiltradaImovelDTO);
            case "valor desc" -> filterOrdenarValorDesc(pesquisaFiltradaImovelDTO);
            default -> filterOrdenarDataDesc(pesquisaFiltradaImovelDTO);
        };

        listaImovel.stream().parallel().forEach(imovel -> {
             if (imovel.getImagensCodigo() == null) {
                imovel.setImagensCodigo(new ArrayList<>());
            }

            imovel.getImagensCodigo().addAll(imagensService.getPorImvCodigo(imovel.getImvCodigo()));
        });

        return listaImovel;
    }

    public Page<ImovelDTO> filterOrdenarDataDesc(PesquisaFiltradaImovelDTO pesquisaFiltradaImovelDTO){
        Pageable pageable = PageRequest.of(pesquisaFiltradaImovelDTO.getPage(), pesquisaFiltradaImovelDTO.getSize());
        return dao.getAllFilter(pesquisaFiltradaImovelDTO.getNgcCodigo(),
                pesquisaFiltradaImovelDTO.getTpiCodigo() != null
                        && !pesquisaFiltradaImovelDTO.getTpiCodigo().isEmpty()
                        ? pesquisaFiltradaImovelDTO.getTpiCodigo()
                        : null,
                pesquisaFiltradaImovelDTO.getStiCodigo() != null
                        && !pesquisaFiltradaImovelDTO.getStiCodigo().isEmpty()
                        ? pesquisaFiltradaImovelDTO.getStiCodigo()
                        : null,
                pesquisaFiltradaImovelDTO.getValorMinimo() != null
                        && pesquisaFiltradaImovelDTO.getValorMinimo() > 0
                        ? pesquisaFiltradaImovelDTO.getValorMinimo() : null,
                pesquisaFiltradaImovelDTO.getValorMaximo() != null
                        && pesquisaFiltradaImovelDTO.getValorMaximo() > 0
                        ? pesquisaFiltradaImovelDTO.getValorMaximo() : null,
                pesquisaFiltradaImovelDTO.getCidCodigo(),
                pesquisaFiltradaImovelDTO.getEndCodigo() != null
                        && !pesquisaFiltradaImovelDTO.getEndCodigo().isEmpty()
                        ? pesquisaFiltradaImovelDTO.getEndCodigo()
                        : null,
                pesquisaFiltradaImovelDTO.getConCodigo() != null
                        && !pesquisaFiltradaImovelDTO.getConCodigo().isEmpty()
                        ? pesquisaFiltradaImovelDTO.getConCodigo()
                        : null,
                pesquisaFiltradaImovelDTO.getImvDormitorio(),
                pesquisaFiltradaImovelDTO.getImvSuite(),
                pesquisaFiltradaImovelDTO.getImvGaragem(),
                pesquisaFiltradaImovelDTO.isImvMinhaCasaMinhaVida(),
                pesquisaFiltradaImovelDTO.isImvMobiliado(),
                pesquisaFiltradaImovelDTO.getLcpCodigo(),
                pesquisaFiltradaImovelDTO.isImvAceitaFinanciamento(),
                pesquisaFiltradaImovelDTO.getAreaTotalMaximo() != null
                        && pesquisaFiltradaImovelDTO.getAreaTotalMaximo() > 0
                        ? pesquisaFiltradaImovelDTO.getAreaTotalMaximo() : null,
                pesquisaFiltradaImovelDTO.getAreaTotalMinimo() != null
                        && pesquisaFiltradaImovelDTO.getAreaTotalMinimo() > 0
                        ? pesquisaFiltradaImovelDTO.getAreaTotalMinimo() : null,
                pesquisaFiltradaImovelDTO.isImvDestaque(),
                pageable);
    }

    public Page<ImovelDTO> filterOrdenarValorAsc(PesquisaFiltradaImovelDTO pesquisaFiltradaImovelDTO){
        Pageable pageable = PageRequest.of(pesquisaFiltradaImovelDTO.getPage(), pesquisaFiltradaImovelDTO.getSize());
        return dao.getAllFilterOrdenarValorAsc(pesquisaFiltradaImovelDTO.getNgcCodigo(),
                pesquisaFiltradaImovelDTO.getTpiCodigo() != null
                        && !pesquisaFiltradaImovelDTO.getTpiCodigo().isEmpty()
                        ? pesquisaFiltradaImovelDTO.getTpiCodigo()
                        : null,
                pesquisaFiltradaImovelDTO.getStiCodigo() != null
                        && !pesquisaFiltradaImovelDTO.getStiCodigo().isEmpty()
                        ? pesquisaFiltradaImovelDTO.getStiCodigo()
                        : null,
                pesquisaFiltradaImovelDTO.getValorMinimo() != null
                        && pesquisaFiltradaImovelDTO.getValorMinimo() > 0
                        ? pesquisaFiltradaImovelDTO.getValorMinimo() : null,
                pesquisaFiltradaImovelDTO.getValorMaximo() != null
                        && pesquisaFiltradaImovelDTO.getValorMaximo() > 0
                        ? pesquisaFiltradaImovelDTO.getValorMaximo() : null,
                pesquisaFiltradaImovelDTO.getCidCodigo(),
                pesquisaFiltradaImovelDTO.getEndCodigo() != null
                        && !pesquisaFiltradaImovelDTO.getEndCodigo().isEmpty()
                        ? pesquisaFiltradaImovelDTO.getEndCodigo()
                        : null,
                pesquisaFiltradaImovelDTO.getConCodigo() != null
                        && !pesquisaFiltradaImovelDTO.getConCodigo().isEmpty()
                        ? pesquisaFiltradaImovelDTO.getConCodigo()
                        : null,
                pesquisaFiltradaImovelDTO.getImvDormitorio(),
                pesquisaFiltradaImovelDTO.getImvSuite(),
                pesquisaFiltradaImovelDTO.getImvGaragem(),
                pesquisaFiltradaImovelDTO.isImvMinhaCasaMinhaVida(),
                pesquisaFiltradaImovelDTO.isImvMobiliado(),
                pesquisaFiltradaImovelDTO.getLcpCodigo(),
                pesquisaFiltradaImovelDTO.isImvAceitaFinanciamento(),
                pesquisaFiltradaImovelDTO.getAreaTotalMaximo() != null
                        && pesquisaFiltradaImovelDTO.getAreaTotalMaximo() > 0
                        ? pesquisaFiltradaImovelDTO.getAreaTotalMaximo() : null,
                pesquisaFiltradaImovelDTO.getAreaTotalMinimo() != null
                        && pesquisaFiltradaImovelDTO.getAreaTotalMinimo() > 0
                        ? pesquisaFiltradaImovelDTO.getAreaTotalMinimo() : null,
                pesquisaFiltradaImovelDTO.isImvDestaque(),
                pageable);
    }

    public Page<ImovelDTO> filterOrdenarValorDesc(PesquisaFiltradaImovelDTO pesquisaFiltradaImovelDTO){
        Pageable pageable = PageRequest.of(pesquisaFiltradaImovelDTO.getPage(), pesquisaFiltradaImovelDTO.getSize());
        return dao.getAllFilterOrdenarValorDesc(pesquisaFiltradaImovelDTO.getNgcCodigo(),
                pesquisaFiltradaImovelDTO.getTpiCodigo() != null
                        && !pesquisaFiltradaImovelDTO.getTpiCodigo().isEmpty()
                        ? pesquisaFiltradaImovelDTO.getTpiCodigo()
                        : null,
                pesquisaFiltradaImovelDTO.getStiCodigo() != null
                        && !pesquisaFiltradaImovelDTO.getStiCodigo().isEmpty()
                        ? pesquisaFiltradaImovelDTO.getStiCodigo()
                        : null,
                pesquisaFiltradaImovelDTO.getValorMinimo() != null
                        && pesquisaFiltradaImovelDTO.getValorMinimo() > 0
                        ? pesquisaFiltradaImovelDTO.getValorMinimo() : null,
                pesquisaFiltradaImovelDTO.getValorMaximo() != null
                        && pesquisaFiltradaImovelDTO.getValorMaximo() > 0
                        ? pesquisaFiltradaImovelDTO.getValorMaximo() : null,
                pesquisaFiltradaImovelDTO.getCidCodigo(),
                pesquisaFiltradaImovelDTO.getEndCodigo() != null
                        && !pesquisaFiltradaImovelDTO.getEndCodigo().isEmpty()
                        ? pesquisaFiltradaImovelDTO.getEndCodigo()
                        : null,
                pesquisaFiltradaImovelDTO.getConCodigo() != null
                        && !pesquisaFiltradaImovelDTO.getConCodigo().isEmpty()
                        ? pesquisaFiltradaImovelDTO.getConCodigo()
                        : null,
                pesquisaFiltradaImovelDTO.getImvDormitorio(),
                pesquisaFiltradaImovelDTO.getImvSuite(),
                pesquisaFiltradaImovelDTO.getImvGaragem(),
                pesquisaFiltradaImovelDTO.isImvMinhaCasaMinhaVida(),
                pesquisaFiltradaImovelDTO.isImvMobiliado(),
                pesquisaFiltradaImovelDTO.getLcpCodigo(),
                pesquisaFiltradaImovelDTO.isImvAceitaFinanciamento(),
                pesquisaFiltradaImovelDTO.getAreaTotalMaximo() != null
                        && pesquisaFiltradaImovelDTO.getAreaTotalMaximo() > 0
                        ? pesquisaFiltradaImovelDTO.getAreaTotalMaximo() : null,
                pesquisaFiltradaImovelDTO.getAreaTotalMinimo() != null
                        && pesquisaFiltradaImovelDTO.getAreaTotalMinimo() > 0
                        ? pesquisaFiltradaImovelDTO.getAreaTotalMinimo() : null,
                pesquisaFiltradaImovelDTO.isImvDestaque(),
                pageable);
    }

    public ImovelDTO getById(Long imvCodigo) {
        ImovelDTO imovel = dao.getByIdDTO(imvCodigo);
        imovel.setImagensCodigo(new ArrayList<>());
        imovel.getImagensCodigo().addAll(imagensService.getPorImvCodigo(imovel.getImvCodigo()));
        adicionaAreLazer(imovel);
        adicionaProximidade(imovel);
        return adicionaImagens(imovel);
    }
    public List<NegocioDTO> getAllNegocio(){
        return dao.getAllNegocio().parallelStream().map(NegocioDTO::new).toList();
    }
    public List<TipoImovelDTO> getAllTipoImovel(){
        return dao.getAllTipoImovel().parallelStream().map(TipoImovelDTO::new).toList();
    }

    public List<ImovelOportunidadeDTO> getAllOportunidade(PaginacaoDTO page) {
        Pageable pageable = PageRequest.of(page.getPage(), page.getSize());
        return dao.getAllOportunidade(pageable).stream().toList();
    }

    public void desativar(Long imvCodigo) {
        Optional<ImovelEntity> imovel = dao.findById(imvCodigo);
        imovel.ifPresent(imovelEntity -> {
            imovelEntity.setImvAtivo(!imovelEntity.getImvAtivo());
            dao.save(imovelEntity);
        });
    }

    public void delete(Long imvCodigo) {
        imovelImagensService.getDeletePorImvCodigo(imvCodigo);
        imovelAreaLazerService.deletePorImvCodigo(imvCodigo);
        imovelProximidadeService.delePorImvCOdigo(imvCodigo);
        Optional<ImovelEntity> imovel = dao.findById(imvCodigo);
        imovel.ifPresent(imovelEntity -> dao.delete(imovelEntity));
    }

    public Page<ImovelDTO> getAll(PesquisaFiltradaImovelDTO pesquisaFiltradaImovelDTO) {
        Pageable pageable = PageRequest.of(pesquisaFiltradaImovelDTO.getPage(), pesquisaFiltradaImovelDTO.getSize());
        return dao.getAll(pageable);
    }

    public ImovelEntity findbyId(Long imvCodigo){
        return dao.findById(imvCodigo).orElse(null);
    }

    public ImovelDTO adicionaImagens(ImovelDTO imovel){
        List<ImagensDTO> listaImagens = imagensService.getAllPorImvCodigoDTO(imovel.getImvCodigo());
        if(!listaImagens.isEmpty()){
            imovel.setImagens(listaImagens);
        }
        return imovel;
    }
    public void adicionaProximidade(ImovelDTO imovel) {
        imovel.setAreaLazer(areaLazerService.getAllPorImvCodigo(imovel.getImvCodigo()));
    }

    public void adicionaAreLazer(ImovelDTO imovel) {
        imovel.setProximidade(proximidadeService.getAllPorImvCodigo(imovel.getImvCodigo()));
    }

    public List<ImovelCardDTO> getAllCard(PaginacaoDTO page) {
        Pageable pageable = PageRequest.of(page.getPage(), page.getSize());
        return dao.getAllCard(pageable).stream().toList();
    }
}


