package br.com.tecnologia.sistema.produto.controller;

import br.com.tecnologia.sistema.produto.dto.PaginacaoDTO;
import br.com.tecnologia.sistema.produto.dto.TipoImovelDTO;
import br.com.tecnologia.sistema.produto.service.TipoImovelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path="/tipoImovel")
public class TipoImovelController {

    @Autowired
    private TipoImovelService dao;

    @PostMapping(path = "/salvar")
    public ResponseEntity<TipoImovelDTO> salvar(@RequestBody(required = true) TipoImovelDTO tipoImovel){
        return ResponseEntity.ok(dao.salvar(tipoImovel));
    }
    @GetMapping(path = "/getAllPorImovelAtivo")
    public ResponseEntity<List<TipoImovelDTO>> getAllPorImovelAtivo(){
        return ResponseEntity.ok(dao.getAllPorImovelAtivo());
    }
    @GetMapping(path = "/getById")
    public ResponseEntity<TipoImovelDTO> getById(@RequestParam(required = false) Long tpiCodigo){
        return ResponseEntity.ok(dao.getByIdDTO(tpiCodigo));
    }

    @PostMapping(path = "/getAllPaginado")
    public ResponseEntity<Page<TipoImovelDTO>> getAllPaginado(@RequestBody PaginacaoDTO paginacao){
        return ResponseEntity.ok(dao.getAllPaginado(paginacao));
    }
    @GetMapping(path = "/delete")
    public void delete(@RequestParam Long tpiCodigo){
        dao.delete(tpiCodigo);
    }

    @GetMapping(path = "/getAll")
    public ResponseEntity<List<TipoImovelDTO>> getAll(){
        return ResponseEntity.ok(dao.getAll());
    }
}
