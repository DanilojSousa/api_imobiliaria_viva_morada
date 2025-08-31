package br.com.tecnologia.sistema.imovel.controller;

import br.com.tecnologia.sistema.imovel.dto.ImagensDTO;
import br.com.tecnologia.sistema.imovel.service.ImagensService;
import br.com.tecnologia.sistema.util.Util;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path="/public/imagens")
public class ImagensPublicController {

    @Autowired
    private ImagensService imagensService;

    @GetMapping("/{imgCodigo}")
    public ResponseEntity<ByteArrayResource> getImagemPorImgCodigo(@PathVariable Long imgCodigo,
                                                                   @RequestParam(required = false, defaultValue = "0") int width,
                                                                   @RequestParam(required = false, defaultValue = "0") int height,
                                                                   @RequestParam String descricao) {
        return Util.formataImagem(imagensService.getImagemPorImgCodigo(imgCodigo),
                                  descricao,
                                  imgCodigo,
                                  width,
                                  height
                                 );
    }
    @GetMapping("/imovel/{imvCodigo}")
    public ResponseEntity<List<ImagensDTO>> getAllPorImvCodigo(@PathVariable Long imvCodigo){
        return ResponseEntity.ok(imagensService.getAllPorImvCodigoDTO(imvCodigo));
    }
}
