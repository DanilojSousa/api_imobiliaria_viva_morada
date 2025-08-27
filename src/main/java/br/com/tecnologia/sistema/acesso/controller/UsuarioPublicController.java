package br.com.tecnologia.sistema.acesso.controller;

import br.com.tecnologia.sistema.acesso.dto.UsuarioAlterarSenhaDTO;
import br.com.tecnologia.sistema.acesso.dto.UsuarioDTO;
import br.com.tecnologia.sistema.acesso.service.UsuarioService;
import br.com.tecnologia.sistema.util.Util;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpStatus;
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
    public ResponseEntity<ByteArrayResource> getImagem(@PathVariable Long usrCodigo,
                                                       @RequestParam(required = false, defaultValue = "0") int width,
                                                       @RequestParam(required = false, defaultValue = "0") int height,
                                                       @RequestParam String descricao) {
        return Util.formataImagem(usuarioService.getByImagem(usrCodigo),
                                  descricao,
                                  usrCodigo,
                                  width,
                                  height
                                 );
    }
    @GetMapping("/{usrCodigo}")
    public ResponseEntity<UsuarioDTO> getByIdDTO(@PathVariable Long usrCodigo) {
        return new ResponseEntity<>(usuarioService.getByIdDTO(usrCodigo), HttpStatus.OK);
    }
}
