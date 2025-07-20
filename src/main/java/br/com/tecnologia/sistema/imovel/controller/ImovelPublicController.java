package br.com.tecnologia.sistema.imovel.controller;

import br.com.tecnologia.sistema.imovel.dto.*;
import br.com.tecnologia.sistema.imovel.service.ImovelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path="/public/imovel")
public class ImovelPublicController {

    @Autowired
    private ImovelService imovelService;

    @PostMapping("/lancamento")
    public ResponseEntity<List<ImovelCardDTO>> getAllLancamento(@RequestBody PaginacaoDTO page){
        return ResponseEntity.ok(imovelService.getAllLancamento(page));
    }
    @PostMapping("/card")
    public ResponseEntity<List<ImovelCardDTO>> getAllCard(@RequestBody PaginacaoDTO page){
        return new ResponseEntity<>(imovelService.getAllCard(page), HttpStatus.OK);
    }
    @GetMapping("/{imvCodigo}")
    public ResponseEntity<ImovelDTO> getById(@PathVariable Long imvCodigo){
        return ResponseEntity.ok(imovelService.getById(imvCodigo));
    }
    @PostMapping("/oportunidade")
    public ResponseEntity<List<ImovelOportunidadeDTO>> getAllOportunidade(@RequestBody PaginacaoDTO page){
        return ResponseEntity.ok(imovelService.getAllOportunidade(page));
    }

    @PostMapping
    public ResponseEntity<Page<ImovelDTO>> getAllFilter(@RequestBody PesquisaFiltradaImovelDTO pesquisaFiltradaImovelDTO){
        return ResponseEntity.ok(imovelService.getAllFilter(pesquisaFiltradaImovelDTO));
    }
    @PostMapping("/visualizacao/{imvCodigo}")
    public void atualizaVisualizacao(@PathVariable Long imvCodigo){
        imovelService.atualizaVisualizacao(imvCodigo);
    }
    @PostMapping("/favorito")
    public  ResponseEntity<Void> atualizaFavorito(@RequestBody ImovelDTO imovel){
        imovelService.atualizaFavorito(imovel);
        return ResponseEntity.ok().build();
    }
    @PostMapping("/compartilhamento/{imvCodigo}")
    public void atualizaCompartilhamento(@PathVariable Long imvCodigo){
        imovelService.atualizaCompartilhamento(imvCodigo);
    }
}
