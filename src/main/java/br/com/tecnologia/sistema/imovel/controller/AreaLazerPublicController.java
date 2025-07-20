package br.com.tecnologia.sistema.imovel.controller;

import br.com.tecnologia.sistema.imovel.dto.AreaLazerDTO;
import br.com.tecnologia.sistema.imovel.service.AreaLazerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path="/public/areaLazer")
public class AreaLazerPublicController {
    @Autowired
    private AreaLazerService areaLazerService;

    @GetMapping("/imovel/{imvCodigo}")
    public ResponseEntity<List<AreaLazerDTO>> getAllPorImvCodigo(@PathVariable Long imvCodigo){
        return ResponseEntity.ok(areaLazerService.getAllPorImvCodigo(imvCodigo));
    }

}
