package br.com.tecnologia.sistema.geral.controller;

import br.com.tecnologia.sistema.geral.dto.EnviarEmailDTO;
import br.com.tecnologia.sistema.geral.service.EnviarEmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/public")
public class EnviarEmailPublicController {
    @Autowired
    private EnviarEmailService dao;

    @PostMapping("/salvar")
    public void salvar(@RequestBody EnviarEmailDTO email) {
        dao.salvar(email);
    }
    @GetMapping("/esqueceuSenha")
    public void esqueceuSenha(@RequestParam String email) {
        dao.esqueceuSenha(email);
    }
}
