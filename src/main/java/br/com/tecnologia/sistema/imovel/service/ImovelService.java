package br.com.tecnologia.sistema.imovel.service;

import br.com.tecnologia.sistema.acesso.model.UsuarioEntity;
import br.com.tecnologia.sistema.acesso.service.UsuarioService;
import br.com.tecnologia.sistema.geral.service.EnviarEmailService;
import br.com.tecnologia.sistema.pessoa.model.EnderecoEntity;
import br.com.tecnologia.sistema.pessoa.service.CidadeService;
import br.com.tecnologia.sistema.pessoa.service.EnderecoService;
import br.com.tecnologia.sistema.imovel.dto.*;
import br.com.tecnologia.sistema.imovel.model.*;
import br.com.tecnologia.sistema.imovel.repository.ImovelRepository;
import br.com.tecnologia.sistema.util.Util;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.*;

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
    @Autowired
    private EnviarEmailService enviarEmailService;
    @Autowired
    private ModelMapper modelMapper;
    @Autowired
    private EntityManager entityManager;

    @Transactional
    public ImovelDTO salvar(ImovelDTO imovelDTO) {
        try {
            boolean novoCadastro = imovelDTO.getImvCodigo() == null;
            ImovelEntity imovel = modelMapper.map(imovelDTO, ImovelEntity.class);
            //deletar imagens
            if (imovel.getImvCodigo() != null) {
                imagensService.deletarPorImvCodigo(imovel.getImvCodigo());
            }
            imovel.setLocalizacaoPraia(
                    Optional.ofNullable(imovelDTO.getLocalizacaoPraia())
                            .map(lp -> localizacaoPraiaService.getById(lp.getLcpCodigo()))
                            .orElse(null)
            );
            imovel.setSituacaoImovel(
                    entityManager.getReference(SituacaoImovelEntity.class, imovelDTO.getSituacaoImovel().getStiCodigo())
            );
            imovel.setTipoImovel(
                    entityManager.getReference(TipoImovelEntity.class, imovelDTO.getTipoImovel().getTpiCodigo())
            );
            imovel.setNegocio(
                    entityManager.getReference(NegocioEntity.class, imovelDTO.getNegocio().getNgcCodigo())
            );
            imovel.setUsuario(
                    entityManager.getReference(UsuarioEntity.class, imovelDTO.getUsuario().getUsrCodigo())
            );
            imovel.setEndereco(
                    entityManager.getReference(EnderecoEntity.class, imovelDTO.getEndereco().getEndCodigo())
            );

            ImovelEntity imovelRetorno = dao.save(imovel);

            Optional.ofNullable(imovelDTO.getImagens())
                    .ifPresent(lista -> lista.forEach(img -> imagensService.salvarImagens(img, imovelRetorno)));

            Optional.ofNullable(imovelDTO.getAreaLazer())
                    .filter(lista -> !lista.isEmpty())
                    .ifPresent(lista -> imovelAreaLazerService.salvaImovelAreaLazer(lista, imovelRetorno));

            Optional.ofNullable(imovelDTO.getProximidade())
                    .filter(lista -> !lista.isEmpty())
                    .ifPresent(lista -> imovelProximidadeService.salvaImovelProximidade(lista, imovelRetorno));

            if (novoCadastro) {
                enviarEmailService.enviarEmailNewsletter(imovelRetorno.getImvCodigo());
            }
            return modelMapper.map(imovelRetorno, ImovelDTO.class);
        } catch (Exception e) {
            throw new IllegalArgumentException(String.format("Erro ao salvar imóvel [ERROR]: %s", e.getMessage()));
        }
    }

    public List<ImovelCardDTO> getAllLancamento(PaginacaoDTO page){
        Pageable pageable = PageRequest.of(page.getPage(), page.getSize());
        return dao.getAllLancamento(pageable).stream().toList();
    }
    public Page<ImovelDTO> getAllFilter(PesquisaFiltradaImovelDTO pesquisaFiltradaImovelDTO){
        try {
            Page<ImovelDTO> listaImovel = filterImovel(pesquisaFiltradaImovelDTO);
            listaImovel.forEach(imovel -> {
                List<ImagensCodigoDTO> imagens = imagensService.getPorImvCodigo(imovel.getImvCodigo());
                if (imagens != null && !imagens.isEmpty()) {
                    imovel.getImagensCodigo().addAll(imagens);
                }
            });
            return listaImovel;
        } catch (Exception e) {
            throw new IllegalArgumentException("Erro buscar imóvel");
        }
    }

    public Page<ImovelDTO> filterImovel(PesquisaFiltradaImovelDTO pesquisaFiltradaImovelDTO){
        Sort.Direction direction = pesquisaFiltradaImovelDTO.getFilter().equals(1)
                                   ? Sort.Direction.ASC
                                   : Sort.Direction.DESC;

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
        try {
            ImovelDTO imovel = dao.getByIdDTO(imvCodigo);
            List<ImagensCodigoDTO> imagens = imagensService.getPorImvCodigo(imvCodigo);
            imovel.setImagensCodigo(imagens != null ? imagens : Collections.emptyList());
            adicionaAreLazer(imovel);
            adicionaProximidade(imovel);
            return adicionaImagens(imovel);
        } catch (Exception e) {
            throw new IllegalArgumentException("Imóvel não encontrado");
        }
    }
    public List<NegocioDTO> getAllNegocio(){
        return dao.getAllNegocio().stream().map(NegocioDTO::new).toList();
    }
    public List<TipoImovelDTO> getAllTipoImovel(){
        return dao.getAllTipoImovel().stream().map(TipoImovelDTO::new).toList();
    }

    public List<ImovelOportunidadeDTO> getAllOportunidade(PaginacaoDTO page) {
        Pageable pageable = PageRequest.of(page.getPage(), page.getSize());
        return dao.getAllOportunidade(pageable).stream().toList();
    }

    public void alternarAtivo(Long imvCodigo) {
        try {
            Optional<ImovelEntity> imovel = dao.findById(imvCodigo);
            imovel.ifPresent(imovelEntity -> {
                imovelEntity.setImvAtivo(!imovelEntity.getImvAtivo());
                dao.save(imovelEntity);
            });
        } catch (Exception e) {
            throw new IllegalArgumentException("Erro ao ativar/desativar imóvel");
        }
    }

    public void delete(Long imvCodigo) {
        try {
            imovelImagensService.getDeletePorImvCodigo(imvCodigo);
            imovelAreaLazerService.deletePorImvCodigo(imvCodigo);
            imovelProximidadeService.delePorImvCOdigo(imvCodigo);
            Optional<ImovelEntity> imovel = dao.findById(imvCodigo);
            imovel.ifPresent(imovelEntity -> dao.delete(imovelEntity));
        } catch (Exception e) {
            throw new IllegalArgumentException("Erro ao deletar Imóvel");
        }
    }

    public Page<ImovelDTO> getAll(PesquisaFiltradaImovelDTO pesquisaFiltradaImovelDTO) {
        Pageable pageable = PageRequest.of(pesquisaFiltradaImovelDTO.getPage(), pesquisaFiltradaImovelDTO.getSize());
        return dao.getAll(pageable);
    }

    public ImovelEntity findbyId(Long imvCodigo){
        return dao.findById(imvCodigo).orElseThrow(() -> new IllegalArgumentException("Imóvel não encontrado"));
    }

    public ImovelDTO adicionaImagens(ImovelDTO imovel){
        Optional.ofNullable(imagensService.getAllPorImvCodigoDTO(imovel.getImvCodigo()))
                .filter(imagens -> !imagens.isEmpty())
                .ifPresent(imovel::setImagens);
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
        Sort.Direction direction = pesquisaFiltradaImovelDTO.getFilter().equals(1)
                                 ? Sort.Direction.ASC
                                 : Sort.Direction.DESC;

        Pageable pageable = PageRequest.of(
                pesquisaFiltradaImovelDTO.getPage(),
                pesquisaFiltradaImovelDTO.getSize(),
                Sort.by(direction, pesquisaFiltradaImovelDTO.getOrdenar())
        );

        UsuarioEntity usuario = Util.getUsuarioLogado();
        boolean isUser = usuario != null && "user".equals(usuario.getRole().getRole());
        Long usrCodigo = isUser ? usuario.getUsrCodigo() : null;

        String pesquisa = Optional.ofNullable(pesquisaFiltradaImovelDTO.getPesquisa())
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .orElse(null);

        if (pesquisa != null) {
            if (pesquisa.matches("\\d+")) {
                return dao.filterImovelDetalhe(pageable, usrCodigo, isUser, Long.parseLong(pesquisa));
            } else {
                return dao.filterImovelDetalhe(pageable, usrCodigo, isUser, pesquisa);
            }
        }
        return dao.filterImovelDetalhe(pageable, usrCodigo, isUser);
    }
    public void atualizaVisualizacao(Long imvCodigo){
        ImovelEntity imovel = findbyId(imvCodigo);
        Long visualizacao = Objects.requireNonNullElse(imovel.getImvVisualizacao(), 0L) + 1L;
        imovel.setImvVisualizacao(visualizacao);
        dao.save(imovel);
    }

    public void atualizaFavorito(ImovelDTO imovelDTO){
        ImovelEntity imovel = findbyId(imovelDTO.getImvCodigo());
        Long favoritoAtual = Objects.requireNonNullElse(imovel.getImvFavorito(), 0L) + 1;
        imovel.setImvFavorito(favoritoAtual);
        dao.save(imovel);
    }

    public void atualizaCompartilhamento(Long imvCodigo){
        ImovelEntity imovel = findbyId(imvCodigo);
        Long favoritoAtual = Objects.requireNonNullElse(imovel.getImvCompartilhamento(), 0L) + 1;
        imovel.setImvCompartilhamento(favoritoAtual);
        dao.save(imovel);
    }

    public ImovelDashboardDTO getDadosDashboard(){
        Long usrCodigo = Optional.ofNullable(Util.getUsuarioLogado())
                                 .filter(u -> "user".equals(u.getRole().getRole()))
                                 .map(UsuarioEntity::getUsrCodigo)
                                 .orElse(null);
        return dao.getDadosDashboard(usrCodigo);
    }

    public Page<ImovelDetalheDashboardDTO> getAllFavorito(PaginacaoDTO page) {
        Pageable pageable = PageRequest.of(page.getPage(), page.getSize());
        Long usrCodigo = Optional.ofNullable(Util.getUsuarioLogado())
                                 .filter(u -> "user".equals(u.getRole().getRole()))
                                 .map(UsuarioEntity::getUsrCodigo)
                                 .orElse(null);
        return dao.getAllFavorito(pageable, usrCodigo);
    }

    public Page<ImovelDetalheDashboardDTO> getAllCompartilhamento(PaginacaoDTO page) {
        Pageable pageable = PageRequest.of(page.getPage(), page.getSize());
        Long usrCodigo = Optional.ofNullable(Util.getUsuarioLogado())
                                 .filter(u -> "user".equals(u.getRole().getRole()))
                                 .map(UsuarioEntity::getUsrCodigo)
                                 .orElse(null);
        return dao.getAllCompartilhamento(pageable, usrCodigo);
    }

    public Page<ImovelDetalheDashboardDTO> getAllVisualizacao(PaginacaoDTO page) {
        Pageable pageable = PageRequest.of(page.getPage(), page.getSize());
        Long usrCodigo = Optional.ofNullable(Util.getUsuarioLogado())
                                 .filter(u -> "user".equals(u.getRole().getRole()))
                                 .map(UsuarioEntity::getUsrCodigo)
                                 .orElse(null);
        return dao.getAllVisualizacao(pageable, usrCodigo);
    }

    public Page<ImovelDetalheDashboardDTO> getAllTotal(PaginacaoDTO page) {
        Pageable pageable = PageRequest.of(page.getPage(), page.getSize());
        Long usrCodigo = Optional.ofNullable(Util.getUsuarioLogado())
                                 .filter(u -> "user".equals(u.getRole().getRole()))
                                 .map(UsuarioEntity::getUsrCodigo)
                                 .orElse(null);
        return dao.getAllTotal(pageable, usrCodigo);
    }

    public Page<ImovelDetalheDashboardDTO> getAllAtivo(PaginacaoDTO page) {
        Pageable pageable = PageRequest.of(page.getPage(), page.getSize());
        Long usrCodigo = Optional.ofNullable(Util.getUsuarioLogado())
                                 .filter(u -> "user".equals(u.getRole().getRole()))
                                 .map(UsuarioEntity::getUsrCodigo)
                                 .orElse(null);
        return dao.getAllAtivo(pageable, usrCodigo);
    }

    public Page<ImovelDetalheDashboardDTO> getAllInativo(PaginacaoDTO page) {
        Pageable pageable = PageRequest.of(page.getPage(), page.getSize());
        Long usrCodigo = Optional.ofNullable(Util.getUsuarioLogado())
                                 .filter(u -> "user".equals(u.getRole().getRole()))
                                 .map(UsuarioEntity::getUsrCodigo)
                                 .orElse(null);
        return dao.getAllInativo(pageable, usrCodigo);
    }
}


