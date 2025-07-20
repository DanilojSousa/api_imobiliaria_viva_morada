package br.com.tecnologia.sistema.pessoa.controller;

import br.com.tecnologia.sistema.pessoa.dto.SituacaoDTO;
import br.com.tecnologia.sistema.pessoa.service.SituacaoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/situacao")
public class SituacaoController {

    @Autowired
    private SituacaoService situacaoService;

    @GetMapping
    public ResponseEntity<List<SituacaoDTO>> getAll(){
        return ResponseEntity.ok(situacaoService.getAll());
    }
	
}
