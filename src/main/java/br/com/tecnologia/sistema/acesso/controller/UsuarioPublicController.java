package br.com.tecnologia.sistema.acesso.controller;

import br.com.tecnologia.sistema.acesso.dto.UsuarioAlterarSenhaDTO;
import br.com.tecnologia.sistema.acesso.dto.UsuarioDTO;
import br.com.tecnologia.sistema.acesso.service.UsuarioService;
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
    private UsuarioService usuarioService;

    @PutMapping("/senha")
    public void alterarSenha(@RequestBody UsuarioAlterarSenhaDTO usuarioAlterarSenhaDTO) {
        usuarioService.aletrarSenha(usuarioAlterarSenhaDTO);
    }

    @GetMapping("/imagem/{usrCodigo}")
    public ResponseEntity<ByteArrayResource> getImagem(@PathVariable Long usrCodigo){
        try{
            ByteArrayResource resource = new ByteArrayResource(usuarioService.getImagemPorUsrCodigo(usrCodigo));

            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"usuario" + usrCodigo + ".png\"")
                    .contentType(MediaType.IMAGE_PNG)
                    .body(resource);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    @GetMapping("/{usrCodigo}")
    public ResponseEntity<UsuarioDTO> getByIdDTO(@PathVariable Long usrCodigo) {
        return new ResponseEntity<>(usuarioService.getByIdDTO(usrCodigo), HttpStatus.OK);
    }
}
