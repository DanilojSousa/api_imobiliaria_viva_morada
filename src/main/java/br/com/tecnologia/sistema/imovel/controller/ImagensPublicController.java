package br.com.tecnologia.sistema.imovel.controller;

import br.com.tecnologia.sistema.imovel.service.ImagensService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path="/public/imagens")
public class ImagensPublicController {

    @Autowired
    private ImagensService dao;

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
