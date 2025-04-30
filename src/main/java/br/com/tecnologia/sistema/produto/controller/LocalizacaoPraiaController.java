package br.com.tecnologia.sistema.produto.controller;

import br.com.tecnologia.sistema.produto.dto.LocalizacaoPraiaDTO;
import br.com.tecnologia.sistema.produto.dto.PaginacaoDTO;
import br.com.tecnologia.sistema.produto.service.LocalizacaoPraiaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path="/localizacao")
public class LocalizacaoPraiaController {

    @Autowired
    private LocalizacaoPraiaService dao;

    @PostMapping(path = "/salvar")
    public ResponseEntity<LocalizacaoPraiaDTO> salvar(@RequestBody(required = false)
                                                      LocalizacaoPraiaDTO localizacaoPraia){
        return ResponseEntity.ok(dao.salvar(localizacaoPraia));
    }

    @GetMapping(path = "/getById")
    public ResponseEntity<LocalizacaoPraiaDTO> getById(@RequestParam(required = false) Long lcpCodigo){
        return ResponseEntity.ok(dao.getByIdDTO(lcpCodigo));
    }

    @PostMapping(path = "/getAllPaginado")
    public ResponseEntity<Page<LocalizacaoPraiaDTO>> getAllPaginado(@RequestBody PaginacaoDTO paginacao){
        return ResponseEntity.ok(dao.getAllPaginado(paginacao));
    }
    @GetMapping(path = "/delete")
    public void delete(@RequestParam Long lcpCodigo){
        dao.delete(lcpCodigo);
    }

    @GetMapping(path = "/getAll")
    public ResponseEntity<List<LocalizacaoPraiaDTO>> getAll(){
        return ResponseEntity.ok(dao.getAll());
    }
}
