package br.com.tecnologia.sistema.pessoa.controller;

import br.com.tecnologia.sistema.pessoa.dto.CondominioDTO;
import br.com.tecnologia.sistema.pessoa.service.CondominioService;
import br.com.tecnologia.sistema.imovel.dto.PaginacaoDTO;
import jakarta.annotation.security.PermitAll;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path="/condominio")
public class CondominioController {

    @Autowired
    private CondominioService dao;

    @PostMapping(path = "/salvar")
    public ResponseEntity<CondominioDTO> salvar(@RequestBody(required = true) CondominioDTO condominio){
        return ResponseEntity.ok(dao.salvar(condominio));
    }

    @GetMapping(path = "/getById")
    public ResponseEntity<CondominioDTO> getById(@RequestParam(required = true) Long conCodigo){
        return ResponseEntity.ok(dao.getById(conCodigo));
    }

    @GetMapping(path = "/getAllPorEndCodigo")
    public ResponseEntity<List<CondominioDTO>> getAllPorEndCodigo(@RequestParam(required = false) Long endCodigo){
        return ResponseEntity.ok(dao.getAllPorEndCodigo(endCodigo));
    }
    @PostMapping(path = "/getAllPorEnderecos")
    public ResponseEntity<List<CondominioDTO>> getAllPorEnderecos(@RequestBody List<Long>  enderecos){
        return ResponseEntity.ok(dao.getAllPorEnderecos(enderecos));
    }

    @GetMapping(path = "/getAllPorImovelAtivo")
    public ResponseEntity<List<CondominioDTO>> getAllPorImovelAtivo(){
        return ResponseEntity.ok(dao.getAllPorImovelAtivo());
    }
    @PostMapping(path = "/getAllPaginado")
    public ResponseEntity<Page<CondominioDTO>> getAllPaginado(@RequestBody PaginacaoDTO paginacao){
        return ResponseEntity.ok(dao.getAllPaginado(paginacao));
    }

    @DeleteMapping(path = "/delete")
    public void delete(@RequestParam Long conCodigo){
        dao.delete(conCodigo);
    }
}
