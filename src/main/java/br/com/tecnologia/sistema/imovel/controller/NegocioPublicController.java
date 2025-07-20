package br.com.tecnologia.sistema.imovel.controller;

import br.com.tecnologia.sistema.imovel.dto.NegocioDTO;
import br.com.tecnologia.sistema.imovel.service.NegocioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path="/public/negocio")
public class NegocioPublicController {

    @Autowired
    private NegocioService negocioService;

    @GetMapping("/ativo")
    public ResponseEntity<List<NegocioDTO>> getAllPorImovelAtivo(){
        return ResponseEntity.ok(negocioService.getAllPorImovelAtivo());
    }
}
