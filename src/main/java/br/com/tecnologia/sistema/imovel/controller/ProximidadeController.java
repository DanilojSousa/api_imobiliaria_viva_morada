package br.com.tecnologia.sistema.imovel.controller;

import br.com.tecnologia.sistema.imovel.dto.PaginacaoDTO;
import br.com.tecnologia.sistema.imovel.dto.ProximidadeDTO;
import br.com.tecnologia.sistema.imovel.service.ProximidadeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path="/proximidade")
public class ProximidadeController {

    @Autowired
    private ProximidadeService proximidadeService;

    @PostMapping
    public ResponseEntity<ProximidadeDTO> salvar(@RequestBody ProximidadeDTO proximidade){
        try{
            return ResponseEntity.ok(proximidadeService.salvarDTO(proximidade));
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }

    }

    @GetMapping
    public ResponseEntity<List<ProximidadeDTO>> getAll(){
        return ResponseEntity.ok(proximidadeService.getAll());
    }

    @PostMapping("/page")
    public ResponseEntity<Page<ProximidadeDTO>> getAllPaginado(@RequestBody PaginacaoDTO paginacao){
        return ResponseEntity.ok(proximidadeService.getAllPaginado(paginacao));
    }
    @DeleteMapping("/{prxCodigo}")
    public void delete(@PathVariable Long prxCodigo){
        proximidadeService.delete(prxCodigo);
    }

    @GetMapping("/{prxCodigo}")
    public ResponseEntity<ProximidadeDTO> getById(@PathVariable(required = false) Long prxCodigo){
        return ResponseEntity.ok(proximidadeService.getByIdDTO(prxCodigo));
    }
}
