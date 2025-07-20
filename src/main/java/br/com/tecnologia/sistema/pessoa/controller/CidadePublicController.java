package br.com.tecnologia.sistema.pessoa.controller;

import br.com.tecnologia.sistema.pessoa.dto.CidadeDTO;
import br.com.tecnologia.sistema.pessoa.service.CidadeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path="/public/cidade")
public class CidadePublicController {

    @Autowired
    private CidadeService cidadeService;

    @GetMapping("/{estCodigo}")
    public ResponseEntity<List<CidadeDTO>> getAllPorEstCodigo(@PathVariable(required = false) Long estCodigo){
        return ResponseEntity.ok(cidadeService.getAllPorEstCodigo(estCodigo));
    }
}
