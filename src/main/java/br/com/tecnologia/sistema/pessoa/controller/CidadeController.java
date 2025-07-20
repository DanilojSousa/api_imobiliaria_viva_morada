package br.com.tecnologia.sistema.pessoa.controller;

import br.com.tecnologia.sistema.pessoa.dto.CidadeDTO;
import br.com.tecnologia.sistema.pessoa.service.CidadeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path="/cidade")
public class CidadeController {

        @Autowired
        private CidadeService cidadeService;

        @GetMapping(path = "/estado/{estCodigo}")
        public ResponseEntity<List<CidadeDTO>> getAllPorEstCodigoGeral(@PathVariable Long estCodigo){
                return ResponseEntity.ok(cidadeService.getAllPorEstCodigoGeral(estCodigo));
        }
}
