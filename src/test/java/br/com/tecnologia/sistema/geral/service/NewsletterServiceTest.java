package br.com.tecnologia.sistema.geral.service;

import br.com.tecnologia.sistema.geral.model.NewsletterEntity;
import br.com.tecnologia.sistema.imovel.service.ImovelService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class NewsletterServiceTest {

    @Autowired
    private NewsletterService newsletterService;

    @Test
    @DisplayName("busca imovel em lançamento")
    public void getAll(){
        List<NewsletterEntity> listaNewsletter = newsletterService.findAll();

        assertThat(listaNewsletter).isNotNull();
        assertThat(listaNewsletter).isNotEmpty();
        assertThat(listaNewsletter.get(0).getNwlEmail()).isNotBlank();
    }

}