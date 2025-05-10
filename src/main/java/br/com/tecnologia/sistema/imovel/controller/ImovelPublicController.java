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
    private ImovelService dao;

    @GetMapping(path = "/getAllLancamento")
    public ResponseEntity<List<ImovelCardDTO>> getAllLancamento(@RequestBody PaginacaoDTO page){
        return ResponseEntity.ok(dao.getAllLancamento(page));
    }

    @PostMapping(path = "/getAllCard")
    public ResponseEntity<List<ImovelCardDTO>> getAllCard(@RequestBody PaginacaoDTO page){
        return new ResponseEntity<>(dao.getAllCard(page), HttpStatus.OK);
    }
    @GetMapping(path = "/getById")
    public ResponseEntity<ImovelDTO> getById(@RequestParam Long imvCodigo){
        return ResponseEntity.ok(dao.getById(imvCodigo));
    }
    @PostMapping(path = "/getAllOportunidade")
    public ResponseEntity<List<ImovelOportunidadeDTO>> getAllOportunidade(@RequestBody PaginacaoDTO page){
        return ResponseEntity.ok(dao.getAllOportunidade(page));
    }

    @PostMapping(path = "/getAllFilter")
    public ResponseEntity<Page<ImovelDTO>> getAllFilter(@RequestBody PesquisaFiltradaImovelDTO pesquisaFiltradaImovelDTO){
        return ResponseEntity.ok(dao.getAllFilter(pesquisaFiltradaImovelDTO));
    }
}
