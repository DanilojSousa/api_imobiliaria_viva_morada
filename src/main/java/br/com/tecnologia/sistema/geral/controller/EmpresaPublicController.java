package br.com.tecnologia.sistema.geral.controller;

import br.com.tecnologia.sistema.geral.dto.EmpresaDTO;
import br.com.tecnologia.sistema.geral.dto.EmpresaEnderecoDTO;
import br.com.tecnologia.sistema.geral.service.EmpresaService;
import br.com.tecnologia.sistema.util.Util;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path="/public/empresa")
public class EmpresaPublicController {

    @Autowired
    private EmpresaService empresaService;

    @GetMapping("/{empCodigo}")
    public EmpresaDTO getById(@PathVariable Long empCodigo){
        return empresaService.getByIdDto(empCodigo);
    }

    @GetMapping("/ativo")
    public ResponseEntity<EmpresaDTO> getByAtivo(){
        return ResponseEntity.ok(empresaService.getByAtivo());
    }

    @GetMapping("/imagem")
    public ResponseEntity<ByteArrayResource> imagem(@RequestParam(required = false, defaultValue = "0") int width,
                                                    @RequestParam(required = false, defaultValue = "0") int height,
                                                    @RequestParam String descricao) {
        EmpresaDTO empresa = empresaService.getByAtivo();
        return Util.formataImagem(empresa.getEmpLogo(),
                                  descricao,
                                  empresa.getEmpCodigo(),
                                  width,
                                  height
                                 );
    }
    @GetMapping("/icone")
    public ResponseEntity<ByteArrayResource> getIcone(@RequestParam(required = false, defaultValue = "0") int width,
                                                      @RequestParam(required = false, defaultValue = "0") int height,
                                                      @RequestParam String descricao) {
        EmpresaDTO empresa = empresaService.getByAtivo();
        return Util.formataImagem(empresa.getEmpIcone(),
                                  descricao,
                                  empresa.getEmpCodigo(),
                                  width,
                                  height
                                 );
    }
    @GetMapping("/contatos")
    public ResponseEntity<EmpresaEnderecoDTO> getByEmpresaEndereco(){
        return ResponseEntity.ok(empresaService.getByEmpresaEndereco());
    }
}
