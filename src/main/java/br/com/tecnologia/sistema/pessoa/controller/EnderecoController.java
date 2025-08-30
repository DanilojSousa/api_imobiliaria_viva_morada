package br.com.tecnologia.sistema.pessoa.controller;

import br.com.tecnologia.sistema.pessoa.dto.EnderecoDTO;
import br.com.tecnologia.sistema.pessoa.service.EnderecoService;
import br.com.tecnologia.sistema.imovel.dto.PaginacaoDTO;
import jakarta.annotation.security.PermitAll;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path="/endereco")
public class EnderecoController {

    @Autowired
    private EnderecoService enderecoService;

    @GetMapping("/cidade/{cidCodigo}")
    public ResponseEntity<List<EnderecoDTO>> getAllPorCidCodigo(@PathVariable Long cidCodigo){
        return ResponseEntity.ok(enderecoService.getAllPorCidCodigo(cidCodigo));
    }

    @GetMapping("/{endCodigo}")
    public ResponseEntity<EnderecoDTO> getById(@PathVariable Long endCodigo){
        return ResponseEntity.ok(enderecoService.getByIdDTO(endCodigo));
    }

    @PostMapping("/page")
    public ResponseEntity<Page<EnderecoDTO>> getAllPaginado(@RequestBody PaginacaoDTO paginacao){
        return ResponseEntity.ok(enderecoService.getAllPaginado(paginacao));
    }
    @DeleteMapping("/{endCodigo}")
    public void delete(@PathVariable Long endCodigo){
        enderecoService.delete(endCodigo);
    }

    @GetMapping
    public ResponseEntity<List<EnderecoDTO>> getAll(){
        return ResponseEntity.ok(enderecoService.getAll());
    }

    @PostMapping
    public ResponseEntity<EnderecoDTO> salvar(@RequestBody(required = true) EnderecoDTO endereco){
        return ResponseEntity.ok(enderecoService.salvar(endereco));
    }

    @GetMapping("/cep/{cep}")
    public ResponseEntity<EnderecoDTO> buscarEnderecoViaCep(@PathVariable String cep){
        return ResponseEntity.ok(enderecoService.buscarEnderecoViaCep(cep));
    }
}
