package br.com.tecnologia.sistema.pessoa.controller;

import br.com.tecnologia.sistema.pessoa.dto.CidadeDTO;
import br.com.tecnologia.sistema.pessoa.service.CidadeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path="/public/cidade")
public class CidadePublicController {

    @Autowired
    private CidadeService dao;

    @GetMapping(path = "/getAllPorEstCodigo")
    public ResponseEntity<List<CidadeDTO>> getAllPorEstCodigo(@RequestParam(required = false) Long estCodigo){
        return ResponseEntity.ok(dao.getAllPorEstCodigo(estCodigo));
    }
}
