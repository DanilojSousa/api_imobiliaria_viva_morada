package br.com.tecnologia.sistema.produto.controller;

import br.com.tecnologia.sistema.produto.dto.ImagensDTO;
import br.com.tecnologia.sistema.produto.service.ImagensService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path="/imagens")
public class ImagensController {

    @Autowired
    private ImagensService dao;

    @GetMapping(path = "/getAllPorImvCodigo")
    public ResponseEntity<List<ImagensDTO>> getAllPorImvCodigo(@RequestParam Long imvCodigo){
        return ResponseEntity.ok(dao.getAllPorImvCodigoDTO(imvCodigo));
    }

    @GetMapping(path = "/getImagem")
    public ResponseEntity<ByteArrayResource> getImagemPorImvCodigo(@RequestParam Long imgCodigo){
        try{
            ByteArrayResource resource = new ByteArrayResource(dao.getImagemPorImvCodigo(imgCodigo));

            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"empresa_" + imgCodigo + ".png\"")
                    .contentType(MediaType.IMAGE_PNG)
                    .body(resource);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}
