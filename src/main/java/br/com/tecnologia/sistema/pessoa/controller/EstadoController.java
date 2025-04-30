package br.com.tecnologia.sistema.pessoa.controller;

import br.com.tecnologia.sistema.pessoa.dto.EstadoCidadeDTO;
import br.com.tecnologia.sistema.pessoa.dto.EstadoDTO;
import br.com.tecnologia.sistema.pessoa.service.EstadoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path="/estado")
public class EstadoController {

    @Autowired
    private EstadoService dao;

    @GetMapping(path = "/getAllPorImovelAtivo")
    public ResponseEntity<List<EstadoCidadeDTO>> getAllPorImovelAtivo(){
        return ResponseEntity.ok(dao.getAllPorImovelAtivo());
    }

    @GetMapping(path = "/getAll")
    public ResponseEntity<List<EstadoDTO>> getAll(){
        return ResponseEntity.ok(dao.getAllDTO());
    }
}
