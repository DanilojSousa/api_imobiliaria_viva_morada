package br.com.tecnologia.sistema.imovel.controller;

import br.com.tecnologia.sistema.imovel.dto.*;
import br.com.tecnologia.sistema.imovel.service.ImovelService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path="/imovel")
public class ImovelController {

    @Autowired
    private ImovelService imovelService;

    @PostMapping
    public ResponseEntity<ImovelDTO> salvar(@RequestBody @Valid ImovelDTO imovel){
        return ResponseEntity.ok(imovelService.salvar(imovel));
    }

    @PostMapping("/desativar/{imvCodigo}")
    public void desativar(@PathVariable Long imvCodigo){
        imovelService.alternarAtivo(imvCodigo);
    }

    @DeleteMapping("/{imvCodigo}")
    public void delete(@PathVariable Long imvCodigo){
        imovelService.delete(imvCodigo);
    }

    @PostMapping("/detalhes")
    public ResponseEntity<Page<ImovelDTO>> getAllFilterDetalhes(@RequestBody PesquisaFiltradaImovelDTO pesquisaFiltradaImovelDTO){
        return ResponseEntity.ok(imovelService.getAllFilterDetalhes(pesquisaFiltradaImovelDTO));
    }
    @PostMapping("/dashboard")
    public ResponseEntity<ImovelDashboardDTO> atualizaDadosDashboard(){
        return ResponseEntity.ok(imovelService.getDadosDashboard());
    }
    @PostMapping("/favorito")
    public ResponseEntity<Page<ImovelDetalheDashboardDTO>> getAllFavorito(@RequestBody PaginacaoDTO page){
        return ResponseEntity.ok(imovelService.getAllFavorito(page));
    }
    @PostMapping("/compartilhamento")
    public ResponseEntity<Page<ImovelDetalheDashboardDTO>> getAllCompartilhamento(@RequestBody PaginacaoDTO page){
        return ResponseEntity.ok(imovelService.getAllCompartilhamento(page));
    }
    @PostMapping("/visualizacao")
    public ResponseEntity<Page<ImovelDetalheDashboardDTO>> getAllVisualizacao(@RequestBody PaginacaoDTO page){
        return ResponseEntity.ok(imovelService.getAllVisualizacao(page));
    }
    @PostMapping("/total")
    public ResponseEntity<Page<ImovelDetalheDashboardDTO>> getAllTotal(@RequestBody PaginacaoDTO page){
        return ResponseEntity.ok(imovelService.getAllTotal(page));
    }
    @PostMapping("/ativo")
    public ResponseEntity<Page<ImovelDetalheDashboardDTO>> getAllAtivo(@RequestBody PaginacaoDTO page){
        return ResponseEntity.ok(imovelService.getAllAtivo(page));
    }
    @PostMapping("/inativo")
    public ResponseEntity<Page<ImovelDetalheDashboardDTO>> getAllInativo(@RequestBody PaginacaoDTO page){
        return ResponseEntity.ok(imovelService.getAllInativo(page));
    }
}
