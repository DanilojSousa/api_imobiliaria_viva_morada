package br.com.tecnologia.sistema.imovel.service;

import br.com.tecnologia.sistema.imovel.dto.ImovelCardDTO;
import br.com.tecnologia.sistema.imovel.dto.PaginacaoDTO;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

//@DataJpaTest
@SpringBootTest
@ActiveProfiles("test")
class ImovelServiceTest {

    @Autowired
    private ImovelService imovelService;

    @Test
    @DisplayName("busca imovel em lançamento")
    void getAllLancamento() {

        var paginacaoDTO = populaPaginacao(1, 5);
        List<ImovelCardDTO> listaImovel = imovelService.getAllLancamento(paginacaoDTO);

        assertThat(listaImovel).isNotNull();
        assertThat(listaImovel).isNotEmpty();
        assertThat(listaImovel.get(0).getImvDescricao()).isNotBlank();
    }

    private PaginacaoDTO populaPaginacao(Integer page, Integer size) {
        PaginacaoDTO paginacaoDTO = new PaginacaoDTO();
        paginacaoDTO.setSize(size);
        paginacaoDTO.setPage(page);
        return paginacaoDTO;
    }
}