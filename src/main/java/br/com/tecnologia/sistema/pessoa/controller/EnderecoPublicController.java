package br.com.tecnologia.sistema.pessoa.controller;

import br.com.tecnologia.sistema.pessoa.dto.EnderecoDTO;
import br.com.tecnologia.sistema.pessoa.service.EnderecoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path="/public/endereco")
public class EnderecoPublicController {

    @Autowired
    private EnderecoService enderecoService;

    @GetMapping("/ativo")
    public ResponseEntity<List<EnderecoDTO>> getAllPorImovelAtivo(){
        return ResponseEntity.ok(enderecoService.getAllPorImovelAtivo());
    }
}
