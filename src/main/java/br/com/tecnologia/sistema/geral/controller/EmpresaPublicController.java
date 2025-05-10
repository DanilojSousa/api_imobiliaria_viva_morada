package br.com.tecnologia.sistema.geral.controller;

import br.com.tecnologia.sistema.geral.dto.EmpresaDTO;
import br.com.tecnologia.sistema.geral.service.EmpresaService;
import jakarta.websocket.server.PathParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path="/public/empresa")
public class EmpresaPublicController {

    @Autowired
    private EmpresaService dao;

    @GetMapping(path = "/getByAtivo")
    public ResponseEntity<EmpresaDTO> getByAtivo(){
        return ResponseEntity.ok(dao.getByAtivo());
    }

    @GetMapping("/imagem")
    public ResponseEntity<ByteArrayResource> imagem(@PathParam("empCodigo") Integer empCodigo) {
        try{
            ByteArrayResource resource = new ByteArrayResource(dao.getByImagem(empCodigo));

            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"empresa_" + empCodigo + ".png\"")
                    .contentType(MediaType.IMAGE_PNG)
                    .body(resource);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}
