package br.com.tecnologia.sistema.api.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class ApiService {
    @Autowired
    private RestTemplate restTemplate;

    // GET genérico
    public <T> T get(String url, Class<T> responseType, Map<String, String> uriVariables) {
        try {
            return restTemplate.getForObject(url, responseType, uriVariables);
        } catch (HttpClientErrorException | HttpServerErrorException e) {
            throw new RuntimeException("Erro HTTP: " + e.getStatusCode() + " - " + e.getResponseBodyAsString(), e);
        } catch (ResourceAccessException e) {
            throw new RuntimeException("Erro de acesso à API (timeout ou rede): " + e.getMessage(), e);
        }
    }

    // GET com headers
    public <T> T getWithHeaders(String url, Class<T> responseType, HttpHeaders headers) {
        try {
            HttpEntity<String> entity = new HttpEntity<>(headers);
            ResponseEntity<T> response = restTemplate.exchange(url, HttpMethod.GET, entity, responseType);
            return response.getBody();
        } catch (HttpClientErrorException | HttpServerErrorException e) {
            throw new RuntimeException("Erro HTTP: " + e.getStatusCode() + " - " + e.getResponseBodyAsString(), e);
        } catch (ResourceAccessException e) {
            throw new RuntimeException("Erro de acesso à API (timeout ou rede): " + e.getMessage(), e);
        }
    }

    // POST genérico
    public <T, R> R post(String url, T request, Class<R> responseType) {
        try {
            return restTemplate.postForObject(url, request, responseType);
        } catch (HttpClientErrorException | HttpServerErrorException e) {
            throw new RuntimeException("Erro HTTP: " + e.getStatusCode() + " - " + e.getResponseBodyAsString(), e);
        } catch (ResourceAccessException e) {
            throw new RuntimeException("Erro de acesso à API (timeout ou rede): " + e.getMessage(), e);
        }
    }

    public <T> T get(String url, ParameterizedTypeReference<T> responseType, Map<String, ?> uriVariables) {
        try {
            ResponseEntity<T> response = restTemplate.exchange(
                    url,
                    HttpMethod.GET,
                    null,
                    responseType,
                    uriVariables
            );
            return response.getBody();
        }  catch (HttpClientErrorException | HttpServerErrorException e) {
            throw new RuntimeException("Erro HTTP: " + e.getStatusCode() + " - " + e.getResponseBodyAsString(), e);
        } catch (ResourceAccessException e) {
            throw new RuntimeException("Erro de acesso à API (timeout ou rede): " + e.getMessage(), e);
        }
    }
}
