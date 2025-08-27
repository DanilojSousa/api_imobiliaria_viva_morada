package br.com.tecnologia.sistema.geral.controller;

import br.com.tecnologia.sistema.geral.dto.EnviarEmailDTO;
import br.com.tecnologia.sistema.geral.service.EnviarEmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/public/email")
public class EnviarEmailPublicController {
    @Autowired
    private EnviarEmailService enviarEmailService;

    @PostMapping
    public void salvar(@RequestBody EnviarEmailDTO email) {
        enviarEmailService.salvar(email);
    }
    @GetMapping("/senha/{emaEmail}")
    public void esqueceuSenha(@PathVariable String emaEmail) {
        enviarEmailService.esqueceuSenha(emaEmail);
    }
}
