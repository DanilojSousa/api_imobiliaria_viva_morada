package br.com.tecnologia.sistema.produto.controller;

import br.com.tecnologia.sistema.produto.dto.*;
import br.com.tecnologia.sistema.produto.service.ImovelService;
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
    @GetMapping(path = "/getAllLancamento")
    public ResponseEntity<List<ImovelDestaqueDTO>> getAllLancamento(){
        return ResponseEntity.ok(dao.getAllLancamento());
    }
    @GetMapping(path = "/getAllDestaque")
    public ResponseEntity<List<ImovelDestaqueDTO>> getAllDestaque(){
        return new ResponseEntity<>(dao.getAllDestaque(), HttpStatus.OK);
    }
    @PostMapping(path = "/getAllFilter")
    public ResponseEntity<Page<ImovelDTO>> getAllFilter(@RequestBody PesquisaFiltradaImovelDTO pesquisaFiltradaImovelDTO){
        return ResponseEntity.ok(dao.getAllFilter(pesquisaFiltradaImovelDTO));
    }
    @GetMapping(path = "/getById")
    public ResponseEntity<ImovelDTO> getById(@RequestParam Long imvCodigo){
        return ResponseEntity.ok(dao.getById(imvCodigo));
    }

    @GetMapping(path = "/getAllOportunidade")
    public ResponseEntity<List<ImovelDestaqueDTO>> getAllOportunidade(){
        return ResponseEntity.ok(dao.getAllOportunidade());
    }
    @GetMapping(path = "/desativar")
    public void desativar(@RequestParam Long imvCodigo){
        dao.desativar(imvCodigo);
    }
    @GetMapping(path = "/delete")
    public void delete(@RequestParam Long imvCodigo){
        dao.delete(imvCodigo);
    }
    @PostMapping(path = "/getAll")
    public ResponseEntity<Page<ImovelDTO>> getAll(@RequestBody PesquisaFiltradaImovelDTO pesquisaFiltradaImovelDTO){
        return ResponseEntity.ok(dao.getAll(pesquisaFiltradaImovelDTO));
    }

}
