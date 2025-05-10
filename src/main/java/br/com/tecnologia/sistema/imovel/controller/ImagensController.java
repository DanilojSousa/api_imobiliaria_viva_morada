package br.com.tecnologia.sistema.imovel.controller;

import br.com.tecnologia.sistema.imovel.dto.ImagensDTO;
import br.com.tecnologia.sistema.imovel.service.ImagensService;
import jakarta.annotation.security.PermitAll;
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

}
