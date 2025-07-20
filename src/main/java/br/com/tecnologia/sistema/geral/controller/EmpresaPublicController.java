package br.com.tecnologia.sistema.geral.controller;

import br.com.tecnologia.sistema.geral.dto.EmpresaDTO;
import br.com.tecnologia.sistema.geral.service.EmpresaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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

    @GetMapping("/imagem/{empCodigo}")
    public ResponseEntity<ByteArrayResource> imagem(@PathVariable Integer empCodigo) {
        try{
            ByteArrayResource resource = new ByteArrayResource(empresaService.getByImagem(empCodigo));

            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"empresa_" + empCodigo + ".png\"")
                    .contentType(MediaType.IMAGE_PNG)
                    .body(resource);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    @GetMapping("/icone/{empCodigo}")
    public ResponseEntity<ByteArrayResource> getIcone(@PathVariable Integer empCodigo) {
        try{
            ByteArrayResource resource = new ByteArrayResource(empresaService.getByIcone(empCodigo));

            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"empresa_" + empCodigo + ".png\"")
                    .contentType(MediaType.IMAGE_PNG)
                    .body(resource);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}
