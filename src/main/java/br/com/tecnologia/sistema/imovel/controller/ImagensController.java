package br.com.tecnologia.sistema.imovel.controller;

import br.com.tecnologia.sistema.imovel.dto.ImagensDTO;
import br.com.tecnologia.sistema.imovel.service.ImagensService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path="/imagens")
public class ImagensController {

    @Autowired
    private ImagensService imagensService;

    @GetMapping("/imovel/{imvCodigo}")
    public ResponseEntity<List<ImagensDTO>> getAllPorImvCodigo(@PathVariable Long imvCodigo){
        return ResponseEntity.ok(imagensService.getAllPorImvCodigoDTO(imvCodigo));
    }

}
