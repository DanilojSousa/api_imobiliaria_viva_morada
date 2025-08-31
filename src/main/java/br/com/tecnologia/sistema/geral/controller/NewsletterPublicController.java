package br.com.tecnologia.sistema.geral.controller;

import br.com.tecnologia.sistema.geral.dto.EnviarEmailDTO;
import br.com.tecnologia.sistema.geral.dto.NewsletterDTO;
import br.com.tecnologia.sistema.geral.service.NewsletterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path="/public/newsletter")
public class NewsletterPublicController {

    @Autowired
    private NewsletterService newsletterService;

    @PostMapping
    public ResponseEntity<NewsletterDTO> salvar(@RequestBody NewsletterDTO newsletter) {
        return ResponseEntity.ok(newsletterService.salvar(newsletter));
    }
    @DeleteMapping(value = "/{nwlCodigo}")
    public void excluir(@PathVariable Long nwlCodigo) {
        newsletterService.excluir(nwlCodigo);
    }
}
