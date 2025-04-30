package br.com.tecnologia.sistema.produto.controller;

import br.com.tecnologia.sistema.produto.dto.AreaLazerDTO;
import br.com.tecnologia.sistema.produto.dto.PaginacaoDTO;
import br.com.tecnologia.sistema.produto.service.AreaLazerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path="/areaLazer")
public class AreaLazerController {

    @Autowired
    private AreaLazerService dao;

    @GetMapping(path = "/getAllPorImvCodigo")
    public ResponseEntity<List<AreaLazerDTO>> getAllPorImvCodigo(@RequestParam Long imvCodigo){
        return ResponseEntity.ok(dao.getAllPorImvCodigo(imvCodigo));
    }

    @PostMapping(path = "/salvar")
    public ResponseEntity<AreaLazerDTO> salvar(@RequestBody AreaLazerDTO areaLazer){
        return ResponseEntity.ok(dao.salvarDTO(areaLazer));
    }

    @GetMapping(path = "/getAll")
    public ResponseEntity<List<AreaLazerDTO>> getAll(){
        return ResponseEntity.ok(dao.getAll());
    }

    @PostMapping(path = "/getAllPaginado")
    public ResponseEntity<Page<AreaLazerDTO>> getAllPaginado(@RequestBody PaginacaoDTO paginacao){
        return ResponseEntity.ok(dao.getAllPaginado(paginacao));
    }
    @GetMapping(path = "/delete")
    public void delete(@RequestParam Long arlCodigo){
        dao.delete(arlCodigo);
    }

    @GetMapping(path = "/getById")
    public ResponseEntity<AreaLazerDTO> getById(@RequestParam(required = false) Long arlCodigo){
        return ResponseEntity.ok(dao.getByIdDTO(arlCodigo));
    }
}
