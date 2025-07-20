package br.com.tecnologia.sistema.geral.controller;

import br.com.tecnologia.sistema.geral.dto.EnviarEmailDTO;
import br.com.tecnologia.sistema.geral.service.EnviarEmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/public")
public class EnviarEmailPublicController {
    @Autowired
    private EnviarEmailService enviarEmailService;

    @PostMapping("/salvar")
    public void salvar(@RequestBody EnviarEmailDTO email) {
        enviarEmailService.salvar(email);
    }
    @PostMapping("/senha")
    public void esqueceuSenha(@PathVariable String emaEmail) {
        enviarEmailService.esqueceuSenha(emaEmail);
    }
}
