package br.com.tecnologia.sistema.util;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class IbgeService {

    private static final String IBGE_URL = "https://servicodados.ibge.gov.br/api/v1/localidades/estados";

    public List<Map<String, Object>> buscarMunicipiosPorEstado(String uf) {
        String url = IBGE_URL + "/" + uf + "/municipios";
        RestTemplate restTemplate = new RestTemplate();
        List<Map<String, Object>> response = restTemplate.getForObject(url, List.class);
        return response != null ? response : new ArrayList<>();
    }
}
