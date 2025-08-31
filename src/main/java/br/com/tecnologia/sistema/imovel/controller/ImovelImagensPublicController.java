package br.com.tecnologia.sistema.imovel.controller;

import br.com.tecnologia.sistema.imovel.dto.ImovelImagensDTO;
import br.com.tecnologia.sistema.imovel.service.ImovelImagensService;
import br.com.tecnologia.sistema.util.Util;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path="/public/imagens")
public class ImovelImagensPublicController {

    @Autowired
    private ImovelImagensService imovelImagensService;

    @GetMapping("/{imgCodigo}")
    public ResponseEntity<ByteArrayResource> getImagemPorImiCodigo(@PathVariable Long imiCodigo,
                                                                   @RequestParam(required = false, defaultValue = "0") int width,
                                                                   @RequestParam(required = false, defaultValue = "0") int height,
                                                                   @RequestParam String descricao) {
        return Util.formataImagem(imovelImagensService.getImagemPorImiCodigo(imiCodigo),
                                  descricao,
                                  imiCodigo,
                                  width,
                                  height
                                 );
    }
    @GetMapping("/imovel/{imvCodigo}")
    public ResponseEntity<List<ImovelImagensDTO>> getAllPorImvCodigo(@PathVariable Long imvCodigo){
        return ResponseEntity.ok(imovelImagensService.getAllPorImvCodigoDTO(imvCodigo));
    }
}
