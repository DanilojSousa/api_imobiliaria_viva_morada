package br.com.tecnologia.sistema.imovel.controller;

import br.com.tecnologia.sistema.imovel.dto.*;
import br.com.tecnologia.sistema.imovel.service.ImovelService;
import jakarta.annotation.security.PermitAll;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path="/imovel")
public class ImovelController {

    @Autowired
    private ImovelService dao;

    @PostMapping(path = "/salvar")
    public ResponseEntity<ImovelDTO> salvar(@RequestBody @Valid ImovelDTO imovel){
        return ResponseEntity.ok(dao.salvar(imovel));
    }

    @GetMapping(path = "/desativar")
    public void desativar(@RequestParam Long imvCodigo){
        dao.desativar(imvCodigo);
    }

    @DeleteMapping(path = "/delete")
    public void delete(@RequestParam Long imvCodigo){
        dao.delete(imvCodigo);
    }

    @PostMapping(path = "/getAll")
    public ResponseEntity<Page<ImovelDTO>> getAll(@RequestBody PesquisaFiltradaImovelDTO pesquisaFiltradaImovelDTO){
        return ResponseEntity.ok(dao.getAll(pesquisaFiltradaImovelDTO));
    }

}
