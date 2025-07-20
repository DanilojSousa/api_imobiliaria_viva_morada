package br.com.tecnologia.sistema.imovel.service;

import br.com.tecnologia.sistema.acesso.model.UsuarioEntity;
import br.com.tecnologia.sistema.acesso.service.UsuarioService;
import br.com.tecnologia.sistema.pessoa.service.CidadeService;
import br.com.tecnologia.sistema.pessoa.service.EnderecoService;
import br.com.tecnologia.sistema.imovel.dto.*;
import br.com.tecnologia.sistema.imovel.model.*;
import br.com.tecnologia.sistema.imovel.repository.ImovelRepository;
import br.com.tecnologia.sistema.util.Util;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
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
        ModelMapper modelMapper = new ModelMapper();
        ImovelEntity imovel = modelMapper.map(imovelDTO, ImovelEntity.class);
//        imovel.setImvCodigo(imovelDTO.getImvCodigo());
//        imovel.setImvDescricao(imovelDTO.getImvDescricao());
//        imovel.setImvData(new Date());
//        imovel.setImvValor(imovelDTO.getImvValor());
//        imovel.setImvObservacao(imovelDTO.getImvObservacao());
//        imovel.setImvOfuro(imovelDTO.getImvOfuro());
//        imovel.setImvBanheira(imovelDTO.getImvBanheira());
//        imovel.setImvHidromassagem(imovelDTO.getImvHidromassagem());
//        imovel.setImvGaragem(imovelDTO.getImvGaragem());
//        imovel.setImvPiscina(imovelDTO.getImvPiscina());
//        imovel.setImvAreaConstruida(imovelDTO.getImvAreaConstruida());
//        imovel.setImvAreaTotal(imovelDTO.getImvAreaTotal());
//        imovel.setImvSuite(imovelDTO.getImvSuite());
//        imovel.setImvAtivo(imovelDTO.getImvAtivo());
//        imovel.setImvDestaque(imovelDTO.getImvDestaque());
//        imovel.setImvBanheiro(imovelDTO.getImvBanheiro());
//        imovel.setImvGaragemCoberta(imovelDTO.getImvGaragemCoberta());
//        imovel.setImvDormitorio(imovelDTO.getImvDormitorio());
//        imovel.setImvSalaJantar(imovelDTO.getImvSalaJantar());
//        imovel.setImvCozinha(imovelDTO.getImvCozinha());
//        imovel.setImvAreaServico(imovelDTO.getImvAreaServico());
//        imovel.setImvSalaEstar(imovelDTO.getImvSalaEstar());
//        imovel.setImvAverbado(imovelDTO.getImvAverbado());
//        imovel.setImvEscriturado(imovelDTO.getImvEscriturado());
//        imovel.setImvAceitaFinanciamento(imovelDTO.getImvAceitaFinanciamento());
//        imovel.setImvMinhaCasaMinhaVida(imovelDTO.getImvMinhaCasaMinhaVida());
//        imovel.setImvMobiliado(imovelDTO.getImvMobiliado());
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
        if(imovelDTO.getImvCodigo() != null){
            imovelImagensService.getDeletePorImvCodigo(imovelRetorno.getImvCodigo());
        }
        imovelDTO.getImagens().forEach(img ->{
            if(img.getImgCodigo() != null){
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
        Page<ImovelDTO> listaImovel = filterImovel(pesquisaFiltradaImovelDTO);

        listaImovel.stream().parallel().forEach(imovel -> {
             if (imovel.getImagensCodigo() == null) {
                imovel.setImagensCodigo(new ArrayList<>());
            }
            imovel.getImagensCodigo().addAll(imagensService.getPorImvCodigo(imovel.getImvCodigo()));
        });

        return listaImovel;
    }

    public Page<ImovelDTO> filterImovel(PesquisaFiltradaImovelDTO pesquisaFiltradaImovelDTO){
        Sort.Direction direction = pesquisaFiltradaImovelDTO.getFilter().equals(1) ?
                                   Sort.Direction.ASC: Sort.Direction.DESC;
        Pageable pageable = PageRequest.of(pesquisaFiltradaImovelDTO.getPage(),
                                           pesquisaFiltradaImovelDTO.getSize(),
                                           Sort.by(direction, pesquisaFiltradaImovelDTO.getOrdenar()));

        return dao.getAllFilter(pesquisaFiltradaImovelDTO.getNgcCodigo(),
                pesquisaFiltradaImovelDTO.getTpiCodigo(),
                pesquisaFiltradaImovelDTO.getStiCodigo(),
                pesquisaFiltradaImovelDTO.getValorMinimo(),
                pesquisaFiltradaImovelDTO.getValorMaximo(),
                pesquisaFiltradaImovelDTO.getCidCodigo(),
                pesquisaFiltradaImovelDTO.getEndCodigo(),
                pesquisaFiltradaImovelDTO.getConCodigo(),
                pesquisaFiltradaImovelDTO.getImvDormitorio(),
                pesquisaFiltradaImovelDTO.getImvSuite(),
                pesquisaFiltradaImovelDTO.getImvGaragem(),
                pesquisaFiltradaImovelDTO.getImvMinhaCasaMinhaVida(),
                pesquisaFiltradaImovelDTO.getImvMobiliado(),
                pesquisaFiltradaImovelDTO.getLcpCodigo(),
                pesquisaFiltradaImovelDTO.getImvAceitaFinanciamento(),
                pesquisaFiltradaImovelDTO.getAreaTotalMaximo(),
                pesquisaFiltradaImovelDTO.getAreaTotalMinimo(),
                pesquisaFiltradaImovelDTO.getImvDestaque(),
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

    public Page<ImovelDTO> getAllFilterDetalhes(PesquisaFiltradaImovelDTO pesquisaFiltradaImovelDTO) {
        Sort.Direction direction = pesquisaFiltradaImovelDTO.getFilter().equals(1) ?
                Sort.Direction.ASC : Sort.Direction.DESC;
        Pageable pageable = PageRequest.of(
                pesquisaFiltradaImovelDTO.getPage(),
                pesquisaFiltradaImovelDTO.getSize(),
                Sort.by(direction, pesquisaFiltradaImovelDTO.getOrdenar())
        );
        UsuarioEntity usuario = Util.getUsuarioLogado();
        if (usuario != null && "user".equals(usuario.getRole().getRole())) {
            return dao.filterImovelDetalhe(pageable, usuario.getUsrCodigo(), true);
        }
        return dao.filterImovelDetalhe(pageable, null, false);
    }
    public void atualizaVisualizacao(Long imvCodigo){
        ImovelEntity imovel = findbyId(imvCodigo);
        imovel.setImvVisualizacao(imovel.getImvVisualizacao() != null ?
                                  imovel.getImvVisualizacao() + 1 :
                                  1);
        dao.save(imovel);
    }

    public void atualizaFavorito(ImovelDTO imovelDTO){
        ImovelEntity imovel = findbyId(imovelDTO.getImvCodigo());
        imovel.setImvFavorito((imovel.getImvFavorito() != null ?
                               imovel.getImvFavorito() :
                               0) + imovelDTO.getImvFavorito());
        dao.save(imovel);
    }

    public void atualizaCompartilhamento(Long imvCodigo){
        ImovelEntity imovel = findbyId(imvCodigo);
        imovel.setImvCompartilhamento(imovel.getImvCompartilhamento() != null ?
                                      imovel.getImvCompartilhamento() + 1 :
                                      1);
        dao.save(imovel);
    }

    public ImovelDashboardDTO getDadosDashboard(){
        UsuarioEntity usuario = Util.getUsuarioLogado();
        if (usuario != null && "user".equals(usuario.getRole().getRole())) {
            return dao.getDadosDashboard(usuario.getUsrCodigo());
        }
        return dao.getDadosDashboard(null);
    }

    public Page<ImovelDetalheDashboardDTO> getAllFavorito(PaginacaoDTO page) {
        Pageable pageable = PageRequest.of(page.getPage(), page.getSize());
        UsuarioEntity usuario = Util.getUsuarioLogado();
        if (usuario != null && "user".equals(usuario.getRole().getRole())) {
            return dao.getAllFavorito(pageable, usuario.getUsrCodigo());
        }
        return dao.getAllFavorito(pageable, null);
    }

    public Page<ImovelDetalheDashboardDTO> getAllCompartilhamento(PaginacaoDTO page) {
        Pageable pageable = PageRequest.of(page.getPage(), page.getSize());
        UsuarioEntity usuario = Util.getUsuarioLogado();
        if (usuario != null && "user".equals(usuario.getRole().getRole())) {
            return dao.getAllCompartilhamento(pageable, usuario.getUsrCodigo());
        }
        return dao.getAllCompartilhamento(pageable, null);
    }

    public Page<ImovelDetalheDashboardDTO> getAllVisualizacao(PaginacaoDTO page) {
        Pageable pageable = PageRequest.of(page.getPage(), page.getSize());
        UsuarioEntity usuario = Util.getUsuarioLogado();
        if (usuario != null && "user".equals(usuario.getRole().getRole())) {
            return dao.getAllVisualizacao(pageable, usuario.getUsrCodigo());
        }
        return dao.getAllVisualizacao(pageable, null);
    }

    public Page<ImovelDetalheDashboardDTO> getAllTotal(PaginacaoDTO page) {
        Pageable pageable = PageRequest.of(page.getPage(), page.getSize());
        UsuarioEntity usuario = Util.getUsuarioLogado();
        if (usuario != null && "user".equals(usuario.getRole().getRole())) {
            return dao.getAllTotal(pageable, usuario.getUsrCodigo());
        }
        return dao.getAllTotal(pageable, null);
    }

    public Page<ImovelDetalheDashboardDTO> getAllAtivo(PaginacaoDTO page) {
        Pageable pageable = PageRequest.of(page.getPage(), page.getSize());
        UsuarioEntity usuario = Util.getUsuarioLogado();
        if (usuario != null && "user".equals(usuario.getRole().getRole())) {
            return dao.getAllAtivo(pageable, usuario.getUsrCodigo());
        }
        return dao.getAllAtivo(pageable, null);
    }

    public Page<ImovelDetalheDashboardDTO> getAllInativo(PaginacaoDTO page) {
        Pageable pageable = PageRequest.of(page.getPage(), page.getSize());
        UsuarioEntity usuario = Util.getUsuarioLogado();
        if (usuario != null && "user".equals(usuario.getRole().getRole())) {
            return dao.getAllInativo(pageable, usuario.getUsrCodigo());
        }
        return dao.getAllInativo(pageable, null);
    }
}


