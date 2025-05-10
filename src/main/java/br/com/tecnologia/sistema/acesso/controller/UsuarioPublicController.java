package br.com.tecnologia.sistema.acesso.controller;

import br.com.tecnologia.sistema.acesso.dto.UsuarioAlterarSenhaDTO;
import br.com.tecnologia.sistema.acesso.service.UsuarioService;
import jakarta.annotation.security.PermitAll;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/public/usuario")
public class UsuarioPublicController {

    @Autowired
    private UsuarioService dao;

    @PutMapping("/alterarSenha")
    public void alterarSenha(@RequestBody @Valid UsuarioAlterarSenhaDTO usuarioAlterarSenhaDTO) {
        dao.aletrarSenha(usuarioAlterarSenhaDTO);
    }

    @GetMapping("/getImagem")
    public ResponseEntity<ByteArrayResource> getImagem(@RequestParam Long usrCodigo){
        try{
            ByteArrayResource resource = new ByteArrayResource(dao.getImagemPorUsrCodigo(usrCodigo));

            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"usuario" + usrCodigo + ".png\"")
                    .contentType(MediaType.IMAGE_PNG)
                    .body(resource);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}
