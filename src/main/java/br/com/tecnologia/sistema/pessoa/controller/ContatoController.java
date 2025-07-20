package br.com.tecnologia.sistema.pessoa.controller;

import br.com.tecnologia.sistema.pessoa.dto.ContatoDTO;
import br.com.tecnologia.sistema.pessoa.service.ContatoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path="/contato")
public class ContatoController {

    @Autowired
    private ContatoService contatoService;

    @GetMapping(path = "/usuario/{usrCodigo}")
    public ContatoDTO getByUsrCodigo(@PathVariable Long usrCodigo){
        return contatoService.getByUsrCodigo(usrCodigo);
    }
}
