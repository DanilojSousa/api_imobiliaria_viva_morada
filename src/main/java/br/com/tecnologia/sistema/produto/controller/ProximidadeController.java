package br.com.tecnologia.sistema.produto.controller;

import br.com.tecnologia.sistema.produto.dto.PaginacaoDTO;
import br.com.tecnologia.sistema.produto.dto.ProximidadeDTO;
import br.com.tecnologia.sistema.produto.service.ProximidadeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path="/proximidade")
public class ProximidadeController {

    @Autowired
    private ProximidadeService dao;
    @GetMapping(path = "/getAllPorImvCodigo")
    public ResponseEntity<List<ProximidadeDTO>> getAllPorImvCodigo(@RequestParam Long imvCodigo){
        return ResponseEntity.ok(dao.getAllPorImvCodigo(imvCodigo));
    }

    @PostMapping(path = "/salvar")
    public ResponseEntity<ProximidadeDTO> salvar(@RequestBody ProximidadeDTO proximidade){
        return ResponseEntity.ok(dao.salvarDTO(proximidade));
    }

    @GetMapping(path = "/getAll")
    public ResponseEntity<List<ProximidadeDTO>> getAll(){
        return ResponseEntity.ok(dao.getAll());
    }

    @PostMapping(path = "/getAllPaginado")
    public ResponseEntity<Page<ProximidadeDTO>> getAllPaginado(@RequestBody PaginacaoDTO paginacao){
        return ResponseEntity.ok(dao.getAllPaginado(paginacao));
    }
    @GetMapping(path = "/delete")
    public void delete(@RequestParam Long prxCodigo){
        dao.delete(prxCodigo);
    }

    @GetMapping(path = "/getById")
    public ResponseEntity<ProximidadeDTO> getById(@RequestParam(required = false) Long prxCodigo){
        return ResponseEntity.ok(dao.getByIdDTO(prxCodigo));
    }
}
