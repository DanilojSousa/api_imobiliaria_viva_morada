package br.com.tecnologia.sistema.imovel.controller;

import br.com.tecnologia.sistema.imovel.dto.PaginacaoDTO;
import br.com.tecnologia.sistema.imovel.dto.TipoImovelDTO;
import br.com.tecnologia.sistema.imovel.service.TipoImovelService;
import jakarta.annotation.security.PermitAll;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path="/tipoImovel")
public class TipoImovelController {

    @Autowired
    private TipoImovelService tipoImovelService;

    @PostMapping
    public ResponseEntity<TipoImovelDTO> salvar(@RequestBody(required = true) TipoImovelDTO tipoImovel){
        return ResponseEntity.ok(tipoImovelService.salvar(tipoImovel));
    }

    @GetMapping("/{tpiCodigo}")
    public ResponseEntity<TipoImovelDTO> getById(@PathVariable(required = false) Long tpiCodigo){
        return ResponseEntity.ok(tipoImovelService.getByIdDTO(tpiCodigo));
    }

    @PostMapping("/page")
    public ResponseEntity<Page<TipoImovelDTO>> getAllPaginado(@RequestBody PaginacaoDTO paginacao){
        return ResponseEntity.ok(tipoImovelService.getAllPaginado(paginacao));
    }
    @DeleteMapping("/{tpiCodigo}")
    public void delete(@PathVariable Long tpiCodigo){
        tipoImovelService.delete(tpiCodigo);
    }

    @GetMapping
    public ResponseEntity<List<TipoImovelDTO>> getAll(){
        return ResponseEntity.ok(tipoImovelService.getAll());
    }
}
