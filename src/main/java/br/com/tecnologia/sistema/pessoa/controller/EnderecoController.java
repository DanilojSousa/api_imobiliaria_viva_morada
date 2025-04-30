package br.com.tecnologia.sistema.pessoa.controller;

import br.com.tecnologia.sistema.pessoa.dto.EnderecoDTO;
import br.com.tecnologia.sistema.pessoa.service.EnderecoService;
import br.com.tecnologia.sistema.produto.dto.PaginacaoDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path="/endereco")
public class EnderecoController {

    @Autowired
    private EnderecoService dao;

    @GetMapping(path = "/getAllPorCidCodigo")
    public ResponseEntity<List<EnderecoDTO>> getAllPorCidCodigo(@RequestParam(required = false) Long cidCodigo){
        return ResponseEntity.ok(dao.getAllPorCidCodigo(cidCodigo));
    }
    @GetMapping(path = "/getAllPorImovelAtivo")
    public ResponseEntity<List<EnderecoDTO>> getAllPorImovelAtivo(){
        return ResponseEntity.ok(dao.getAllPorImovelAtivo());
    }

    @GetMapping(path = "/getById")
    public ResponseEntity<EnderecoDTO> getById(@RequestParam(required = false) Long endCodigo){
        return ResponseEntity.ok(dao.getByIdDTO(endCodigo));
    }

    @PostMapping(path = "/getAllPaginado")
    public ResponseEntity<Page<EnderecoDTO>> getAllPaginado(@RequestBody PaginacaoDTO paginacao){
        return ResponseEntity.ok(dao.getAllPaginado(paginacao));
    }
    @GetMapping(path = "/delete")
    public void delete(@RequestParam Long endCodigo){
        dao.delete(endCodigo);
    }

    @GetMapping(path = "/getAll")
    public ResponseEntity<List<EnderecoDTO>> getAll(){
        return ResponseEntity.ok(dao.getAll());
    }

    @PostMapping(path = "/salvar")
    public ResponseEntity<EnderecoDTO> salvar(@RequestBody(required = true) EnderecoDTO endereco){
        return ResponseEntity.ok(dao.salvar(endereco));
    }

}
