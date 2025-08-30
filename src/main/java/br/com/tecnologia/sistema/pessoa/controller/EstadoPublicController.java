package br.com.tecnologia.sistema.pessoa.controller;

import br.com.tecnologia.sistema.api.service.IbgeService;
import br.com.tecnologia.sistema.pessoa.dto.EstadoCidadeDTO;
import br.com.tecnologia.sistema.pessoa.service.EstadoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path="/public/estado")
public class EstadoPublicController {

    @Autowired
    private EstadoService estadoService;

    @GetMapping("/ativo")
    public ResponseEntity<List<EstadoCidadeDTO>> getAllPorImovelAtivo(){
        return ResponseEntity.ok(estadoService.getAllPorImovelAtivo());
    }
}
