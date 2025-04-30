package br.com.tecnologia.sistema.geral.controller;

import br.com.tecnologia.sistema.geral.dto.EnviaEmailExternoDTO;
import br.com.tecnologia.sistema.geral.service.EnviarEmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/emailExterno")
public class EnviarEmailExternoController {

    @Autowired
    private EnviarEmailService dao;

    @PostMapping(path = "/envia")
    public void enviaEmailExterno(@RequestBody EnviaEmailExternoDTO enviaEmailExterno){
        dao.enviaEmailExterno(enviaEmailExterno);
    }
}
