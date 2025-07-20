package br.com.tecnologia.sistema.imovel.controller;

import br.com.tecnologia.sistema.imovel.dto.NegocioDTO;
import br.com.tecnologia.sistema.imovel.dto.PaginacaoDTO;
import br.com.tecnologia.sistema.imovel.service.NegocioService;
import jakarta.annotation.security.PermitAll;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path="/negocio")
public class NegocioController {
    @Autowired
    private NegocioService negocioService;

    @PostMapping
    public ResponseEntity<NegocioDTO> salvar(@RequestBody(required = true) NegocioDTO negocio){
        return ResponseEntity.ok(negocioService.salvar(negocio));
    }

    @GetMapping("/{ngcCodigo}")
    public ResponseEntity<NegocioDTO> getById(@PathVariable(required = false) Long ngcCodigo){
        return ResponseEntity.ok(negocioService.getByIdDTO(ngcCodigo));
    }

    @PostMapping("/page")
    public ResponseEntity<Page<NegocioDTO>> getAllPaginado(@RequestBody PaginacaoDTO paginacao){
        return ResponseEntity.ok(negocioService.getAllPaginado(paginacao));
    }
    @DeleteMapping("/{ngcCodigo}")
    public void delete(@PathVariable Long ngcCodigo){
        negocioService.delete(ngcCodigo);
    }

    @GetMapping
    public ResponseEntity<List<NegocioDTO>> getAll(){
        return ResponseEntity.ok(negocioService.getAll());
    }
}
