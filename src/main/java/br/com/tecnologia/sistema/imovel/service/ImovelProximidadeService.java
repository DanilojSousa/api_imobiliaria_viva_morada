package br.com.tecnologia.sistema.imovel.service;

import br.com.tecnologia.sistema.imovel.dto.ProximidadeDTO;
import br.com.tecnologia.sistema.imovel.model.*;
import br.com.tecnologia.sistema.imovel.repository.ImovelProximidadeRepository;
import jakarta.persistence.EntityManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class ImovelProximidadeService {

    @Autowired
    private ImovelProximidadeRepository dao;
    @Autowired
    private EntityManager entityManager;

    public ImovelProximidadeEntity salvar(ProximidadeEntity proximidade, ImovelEntity imovel) {
        try {
            Objects.requireNonNull(proximidade, "Proximidade não pode ser null");
            Objects.requireNonNull(imovel, "Imovel não pode ser null");
            ImovelProximidadeEntity imovelProximidade = Optional.ofNullable(getByPorImvCodigoAndarlCodigo(imovel.getImvCodigo(), proximidade.getPrxCodigo()))
                    .orElseGet(ImovelProximidadeEntity::new);
            imovelProximidade.setImovel(imovel);
            imovelProximidade.setProximidade(proximidade);
            return dao.save(imovelProximidade);
        } catch (Exception e) {
            throw new IllegalArgumentException("Erro ao salvar imóvel proximidade");
        }
    }

    public ImovelProximidadeEntity getByPorImvCodigoAndarlCodigo(Long imvCodigo, Long prxCodigo) {
        return dao.getByPorImvCodigoAndarlCodigo(imvCodigo, prxCodigo);
    }

    public ImovelProximidadeEntity getById(Long impCodigo){
        return dao.findById(impCodigo)
                  .orElseThrow(() -> new IllegalArgumentException("Imóvel proximidade não foi encontrado"));
    }
    public void delete(ImovelProximidadeEntity imovelProximidade){
        Optional.ofNullable(getById(imovelProximidade.getImpCodigo()))
                .ifPresentOrElse(
                        dao::delete,
                        () -> {
                            throw new IllegalArgumentException("Erro ao deletar o imóvel proximidade");
                        }
                );
    }
    public void delePorImvCOdigo(Long imvCodigo) {
        dao.deleteAll(getAllPorImvCodigo(imvCodigo));
    }

    public List<ImovelProximidadeEntity> getAllPorImvCodigo(Long imvCodigo) {
        return dao.getAllPorImvCodigo(imvCodigo);
    }

    public void salvaImovelProximidade(List<ProximidadeDTO> lista, ImovelEntity imovel) {
        try {
            List<ImovelProximidadeEntity> listaProximidade = lista.stream()
                    .map(p -> {
                        ProximidadeEntity proximidade = entityManager.getReference(ProximidadeEntity.class, p.getPrxCodigo());
                        ImovelProximidadeEntity imovelProximidade = new ImovelProximidadeEntity();
                        imovelProximidade.setImovel(imovel);
                        imovelProximidade.setProximidade(proximidade);
                        return imovelProximidade;
                    })
                    .toList();

            if (!listaProximidade.isEmpty()) {
                dao.saveAll(listaProximidade);
            }
        } catch (Exception e) {
            throw new IllegalArgumentException("Erro ao salvar imóvel proximidade");
        }
    }
}
