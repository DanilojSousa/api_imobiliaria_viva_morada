package br.com.tecnologia.sistema.imovel.controller;

import br.com.tecnologia.sistema.imovel.dto.PaginacaoDTO;
import br.com.tecnologia.sistema.imovel.dto.SituacaoImovelDTO;
import br.com.tecnologia.sistema.imovel.service.SituacaoImovelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path="/situacao/imovel")
public class SituacaoImovelController {
    @Autowired
    private SituacaoImovelService situacaoImovelService;

    @PostMapping
    public ResponseEntity<SituacaoImovelDTO> salvar(@RequestBody(required = false)
                                                    SituacaoImovelDTO situacaoImovel){
        return ResponseEntity.ok(situacaoImovelService.salvar(situacaoImovel));
    }
    @GetMapping("/{stiCodigo}")
    public ResponseEntity<SituacaoImovelDTO> getById(@PathVariable(required = false) Long stiCodigo){
        return ResponseEntity.ok(situacaoImovelService.getByIdDTO(stiCodigo));
    }

    @PostMapping("/page")
    public ResponseEntity<Page<SituacaoImovelDTO>> getAllPaginado(@RequestBody PaginacaoDTO paginacao){
        return ResponseEntity.ok(situacaoImovelService.getAllPaginado(paginacao));
    }
    @DeleteMapping("/{stiCodigo}")
    public void delete(@PathVariable Long stiCodigo){
        situacaoImovelService.delete(stiCodigo);
    }

    @GetMapping
    public ResponseEntity<List<SituacaoImovelDTO>> getAll(){
        return ResponseEntity.ok(situacaoImovelService.getAll());
    }
}
