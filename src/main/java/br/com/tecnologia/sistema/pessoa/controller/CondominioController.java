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
    private CondominioService condominioService;

    @PostMapping
    public ResponseEntity<CondominioDTO> salvar(@RequestBody(required = true) CondominioDTO condominio){
        return ResponseEntity.ok(condominioService.salvar(condominio));
    }

    @GetMapping("/{conCodigo}")
    public ResponseEntity<CondominioDTO> getById(@PathVariable(required = true) Long conCodigo){
        return ResponseEntity.ok(condominioService.getById(conCodigo));
    }

    @GetMapping(path = "/endereco/{endCodigo}")
    public ResponseEntity<List<CondominioDTO>> getAllPorEndCodigo(@PathVariable Long endCodigo){
        return ResponseEntity.ok(condominioService.getAllPorEndCodigo(endCodigo));
    }
    @PostMapping("/endereco")
    public ResponseEntity<List<CondominioDTO>> getAllPorEnderecos(@RequestBody List<Long> enderecos){
        return ResponseEntity.ok(condominioService.getAllPorEnderecos(enderecos));
    }

    @GetMapping("/ativo")
    public ResponseEntity<List<CondominioDTO>> getAllPorImovelAtivo(){
        return ResponseEntity.ok(condominioService.getAllPorImovelAtivo());
    }
    @PostMapping("/page")
    public ResponseEntity<Page<CondominioDTO>> getAllPaginado(@RequestBody PaginacaoDTO paginacao){
        return ResponseEntity.ok(condominioService.getAllPaginado(paginacao));
    }

    @DeleteMapping("/{conCodigo}")
    public void delete(@PathVariable Long conCodigo){
        condominioService.delete(conCodigo);
    }
}
