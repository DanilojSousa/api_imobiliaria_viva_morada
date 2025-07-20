package br.com.tecnologia.sistema.imovel.controller;

import br.com.tecnologia.sistema.imovel.dto.TipoImovelDTO;
import br.com.tecnologia.sistema.imovel.service.TipoImovelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path="/public/tipoImovel")
public class TipoImovelPublicController {

    @Autowired
    private TipoImovelService tipoImovelService;

    @GetMapping("/ativo")
    public ResponseEntity<List<TipoImovelDTO>> getAllPorImovelAtivo(){
        return ResponseEntity.ok(tipoImovelService.getAllPorImovelAtivo());
    }
}
