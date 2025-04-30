package br.com.tecnologia.sistema.produto.controller;

import br.com.tecnologia.sistema.produto.dto.PaginacaoDTO;
import br.com.tecnologia.sistema.produto.dto.SituacaoImovelDTO;
import br.com.tecnologia.sistema.produto.service.SituacaoImovelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path="/situacao/imovel")
public class SituacaoImovelController {
    @Autowired
    private SituacaoImovelService dao;

    @PostMapping(path = "/salvar")
    public ResponseEntity<SituacaoImovelDTO> salvar(@RequestBody(required = false)
                                                    SituacaoImovelDTO situacaoImovel){
        return ResponseEntity.ok(dao.salvar(situacaoImovel));
    }
    @GetMapping(path = "/getById")
    public ResponseEntity<SituacaoImovelDTO> getById(@RequestParam(required = false) Long stiCodigo){
        return ResponseEntity.ok(dao.getByIdDTO(stiCodigo));
    }

    @PostMapping(path = "/getAllPaginado")
    public ResponseEntity<Page<SituacaoImovelDTO>> getAllPaginado(@RequestBody PaginacaoDTO paginacao){
        return ResponseEntity.ok(dao.getAllPaginado(paginacao));
    }
    @GetMapping(path = "/delete")
    public void delete(@RequestParam Long stiCodigo){
        dao.delete(stiCodigo);
    }

    @GetMapping(path = "/getAll")
    public ResponseEntity<List<SituacaoImovelDTO>> getAll(){
        return ResponseEntity.ok(dao.getAll());
    }
}
