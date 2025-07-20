package br.com.tecnologia.sistema.imovel.controller;

import br.com.tecnologia.sistema.imovel.dto.AreaLazerDTO;
import br.com.tecnologia.sistema.imovel.dto.PaginacaoDTO;
import br.com.tecnologia.sistema.imovel.service.AreaLazerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path="/areaLazer")
public class AreaLazerController {

    @Autowired
    private AreaLazerService areaLazerService;

    @PostMapping
    public ResponseEntity<AreaLazerDTO> salvar(@RequestBody AreaLazerDTO areaLazer){
        return ResponseEntity.ok(areaLazerService.salvarDTO(areaLazer));
    }

    @GetMapping
    public ResponseEntity<List<AreaLazerDTO>> getAll(){
        return ResponseEntity.ok(areaLazerService.getAll());
    }

    @PostMapping("/filter")
    public ResponseEntity<Page<AreaLazerDTO>> getAllPaginado(@RequestBody PaginacaoDTO paginacao){
        return ResponseEntity.ok(areaLazerService.getAllPaginado(paginacao));
    }
    @DeleteMapping("/{arlCodigo}")
    public void delete(@PathVariable Long arlCodigo){
        areaLazerService.delete(arlCodigo);
    }

    @GetMapping("/{arlCodigo}")
    public ResponseEntity<AreaLazerDTO> getById(@PathVariable(required = false) Long arlCodigo){
        return ResponseEntity.ok(areaLazerService.getByIdDTO(arlCodigo));
    }
}
