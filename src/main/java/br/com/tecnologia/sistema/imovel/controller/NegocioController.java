package br.com.tecnologia.sistema.imovel.controller;

import br.com.tecnologia.sistema.imovel.dto.NegocioDTO;
import br.com.tecnologia.sistema.imovel.dto.PaginacaoDTO;
import br.com.tecnologia.sistema.imovel.service.NegocioService;
import jakarta.annotation.security.PermitAll;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path="/negocio")
public class NegocioController {
    @Autowired
    private NegocioService dao;

    @PostMapping(path = "/salvar")
    public ResponseEntity<NegocioDTO> salvar(@RequestBody(required = true) NegocioDTO negocio){
        return ResponseEntity.ok(dao.salvar(negocio));
    }

    @GetMapping(path = "/getById")
    public ResponseEntity<NegocioDTO> getById(@RequestParam(required = false) Long ngcCodigo){
        return ResponseEntity.ok(dao.getByIdDTO(ngcCodigo));
    }

    @PostMapping(path = "/getAllPaginado")
    public ResponseEntity<Page<NegocioDTO>> getAllPaginado(@RequestBody PaginacaoDTO paginacao){
        return ResponseEntity.ok(dao.getAllPaginado(paginacao));
    }
    @DeleteMapping(path = "/delete")
    public void delete(@RequestParam Long ngcCodigo){
        dao.delete(ngcCodigo);
    }

    @GetMapping(path = "/getAll")
    public ResponseEntity<List<NegocioDTO>> getAll(){
        return ResponseEntity.ok(dao.getAll());
    }
}
