package br.com.tecnologia.sistema.api.service;

import br.com.tecnologia.sistema.api.apiViaCep.ViaCepRetorno;
import br.com.tecnologia.sistema.pessoa.model.CidadeEntity;
import br.com.tecnologia.sistema.pessoa.model.EstadoEntity;
import br.com.tecnologia.sistema.pessoa.model.RegiaoCidadeEntity;
import br.com.tecnologia.sistema.pessoa.model.RegiaoEstadoEntity;
import br.com.tecnologia.sistema.pessoa.service.CidadeService;
import br.com.tecnologia.sistema.pessoa.service.EstadoService;
import br.com.tecnologia.sistema.pessoa.service.RegiaoCidadeService;
import br.com.tecnologia.sistema.pessoa.service.RegiaoEstadoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class IbgeService {

    @Value("${ibge.url}")
    private String ibgeUrl;
    @Autowired
    private ApiService apiService;
    @Autowired
    private RegiaoCidadeService regiaoCidadeService;
    @Autowired
    private RegiaoEstadoService regiaoEstadoService;
    @Autowired
    private EstadoService estadoService;
    @Autowired
    private CidadeService cidadeService;

    public List<Map<String, Object>> buscarMunicipiosPorEstado(String uf) {
        return apiService.get(
                ibgeUrl,
                new ParameterizedTypeReference<List<Map<String, Object>>>() {},
                Map.of("uf", uf));
    }

    public void cadastrarCidadesPorUf(){
        List<EstadoEntity> listaEstado = estadoService.getAll();
        for (EstadoEntity est:listaEstado) {
            var response = buscarMunicipiosPorEstado(est.getEstSigla());
            if (response != null) {
                for (Map<String, Object> municipio : response) {
                    Integer id = (Integer) municipio.get("id");
                    String nome = (String) municipio.get("nome");
                    CidadeEntity cidade = new CidadeEntity();
                    cidade.setCidDescricao(nome);
                    cidade.setCidCodigoIbge(id);

                    Map<String, Object> regiaoImediata = (Map<String, Object>) municipio.get("regiao-imediata");
                    if (regiaoImediata != null) {
                        Integer idRegiaoImediata = (Integer) regiaoImediata.get("id");
                        String nomeRegiaoImediata = (String) regiaoImediata.get("nome");
                        RegiaoCidadeEntity regiao = regiaoCidadeService.getByCodigoIbge(idRegiaoImediata);
                        if(regiao != null){
                            cidade.setRegiaoCidade(regiao);
                        }else {
                            regiao = new RegiaoCidadeEntity();
                            regiao.setRecDescricao(nomeRegiaoImediata);
                            regiao.setRecCodigoIbge(idRegiaoImediata);
                            regiao = regiaoCidadeService.salva(regiao);
                            cidade.setRegiaoCidade(regiao);
                        }
                        Map<String, Object> regiaoIntermediaria = (Map<String, Object>) regiaoImediata.get("regiao-intermediaria");
                        if (regiaoIntermediaria != null) {
                            Map<String, Object> ufMap = (Map<String, Object>) regiaoIntermediaria.get("UF");
                            if (ufMap != null) {
                                Integer idUf = (Integer) ufMap.get("id");
                                est.setEstCodigoIbge(idUf);
                                Map<String, Object> regMap = (Map<String, Object>) ufMap.get("regiao");
                                if (regMap != null) {
                                    Integer idreg = (Integer) regMap.get("id");
                                    String nomereg = (String) regMap.get("nome");
                                    RegiaoEstadoEntity regiaoEstado = regiaoEstadoService.getByCodigoIbge(idreg);
                                    if(regiaoEstado != null){
                                        est.setRegiaoEstado(regiaoEstado);
                                    }else {
                                        regiaoEstado = new RegiaoEstadoEntity();
                                        regiaoEstado.setReeDescricao(nomereg);
                                        regiaoEstado.setReeCodigoIbge(idreg);
                                        regiaoEstado = regiaoEstadoService.salva(regiaoEstado);
                                        est.setRegiaoEstado(regiaoEstado);
                                    }
                                    cidade.setEstado(estadoService.salva(est));
                                }
                            }
                        }
                    }
                    cidadeService.salva(cidade);
                }
            }
        }
    }
}
