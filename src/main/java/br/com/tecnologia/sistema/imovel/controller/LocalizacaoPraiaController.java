package br.com.tecnologia.sistema.imovel.controller;

import br.com.tecnologia.sistema.imovel.dto.LocalizacaoPraiaDTO;
import br.com.tecnologia.sistema.imovel.dto.PaginacaoDTO;
import br.com.tecnologia.sistema.imovel.service.LocalizacaoPraiaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path="/localizacao")
public class LocalizacaoPraiaController {

    @Autowired
    private LocalizacaoPraiaService localizacaoPraiaService;

    @PostMapping
    public ResponseEntity<LocalizacaoPraiaDTO> salvar(@RequestBody(required = false)
                                                      LocalizacaoPraiaDTO localizacaoPraia){
        return ResponseEntity.ok(localizacaoPraiaService.salvar(localizacaoPraia));
    }

    @GetMapping("/{lcpCodigo}")
    public ResponseEntity<LocalizacaoPraiaDTO> getById(@PathVariable(required = false) Long lcpCodigo){
        return ResponseEntity.ok(localizacaoPraiaService.getByIdDTO(lcpCodigo));
    }

    @PostMapping("/page")
    public ResponseEntity<Page<LocalizacaoPraiaDTO>> getAllPaginado(@RequestBody PaginacaoDTO paginacao){
        return ResponseEntity.ok(localizacaoPraiaService.getAllPaginado(paginacao));
    }
    @DeleteMapping("/{lcpCodigo}")
    public void delete(@PathVariable Long lcpCodigo){
        localizacaoPraiaService.delete(lcpCodigo);
    }

    @GetMapping
    public ResponseEntity<List<LocalizacaoPraiaDTO>> getAll(){
        return ResponseEntity.ok(localizacaoPraiaService.getAll());
    }
}
