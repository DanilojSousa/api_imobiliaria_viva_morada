package br.com.tecnologia.sistema.imovel.controller;

import br.com.tecnologia.sistema.imovel.dto.ProximidadeDTO;
import br.com.tecnologia.sistema.imovel.service.ProximidadeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path="/public/proximidade")
public class ProximidadePublicController {
    @Autowired
    private ProximidadeService proximidadeService;

    @GetMapping("/imovel/{imvCodigo}")
    public ResponseEntity<List<ProximidadeDTO>> getAllPorImvCodigo(@PathVariable Long imvCodigo){
        return ResponseEntity.ok(proximidadeService.getAllPorImvCodigo(imvCodigo));
    }
}
