package br.com.tecnologia.sistema.api.service;

import br.com.tecnologia.sistema.api.apiViaCep.ViaCepRetorno;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class ViaCepService {

    @Autowired
    private ApiService apiService;
    @Value("${viacep.url}")
    private String viaCepUrl;

    public ViaCepRetorno buscarEnderecoViaCep(String cep){
        String cepNumerico = cep.replaceAll("\\D", ""); // garante só números
        return apiService.get(viaCepUrl, ViaCepRetorno.class, Map.of("cep", cepNumerico));
    }
}
