package br.com.tecnologia.sistema.imovel.service;

import br.com.tecnologia.sistema.imovel.dto.AreaLazerDTO;
import br.com.tecnologia.sistema.imovel.model.AreaLazerEntity;
import br.com.tecnologia.sistema.imovel.model.ImovelAreaLazerEntity;
import br.com.tecnologia.sistema.imovel.model.ImovelEntity;
import br.com.tecnologia.sistema.imovel.repository.ImovelAreaLazerRepository;
import jakarta.persistence.EntityManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class ImovelAreaLazerService {

    @Autowired
    private ImovelAreaLazerRepository dao;
    @Autowired
    private EntityManager entityManager;

    public ImovelAreaLazerEntity salvar(AreaLazerEntity areaLazer, ImovelEntity imovel) {
        Objects.requireNonNull(areaLazer, "Area de Lazer não pode ser null");
        Objects.requireNonNull(imovel, "Imovel não pode ser null");
        try {
            ImovelAreaLazerEntity imovelAreaLazer = Optional.ofNullable(getByPorImvCodigoAndArlCodigo(imovel.getImvCodigo(), areaLazer.getArlCodigo()))
                                                            .orElseGet(ImovelAreaLazerEntity::new);
            imovelAreaLazer.setImovel(imovel);
            imovelAreaLazer.setAreaLazer(areaLazer);
            return dao.save(imovelAreaLazer);
        } catch (Exception e) {
            throw new IllegalArgumentException("Erro ao salvar imovel lazer");
        }
    }

    public ImovelAreaLazerEntity getByPorImvCodigoAndArlCodigo(Long imvCodigo, Long arlCodigo) {
        return dao.getByPorImvCodigoAndArlCodigo(imvCodigo, arlCodigo);
    }

    public ImovelAreaLazerEntity getById(Long ialCodigo){
        return dao.findById(ialCodigo)
                  .orElseThrow(() -> new IllegalArgumentException("Area de lazer não foi encontrado"));
    }

    public void delete(ImovelAreaLazerEntity imovelAreaLazer){
        Optional.ofNullable(getById(imovelAreaLazer.getIalCodigo()))
                        .ifPresentOrElse(
                                dao::delete,
                                () -> {
                                    throw new IllegalArgumentException("Erro ao deletar Imóvel Area lazer");
                                }
                        );
    }

    public void deletePorImvCodigo(Long imvCodigo) {
        dao.deleteAll(getAllPorImvCodigo(imvCodigo));
    }

    private List<ImovelAreaLazerEntity> getAllPorImvCodigo(Long imvCodigo) {
        return dao.getAllPorImvCodigo(imvCodigo);
    }

    public void salvaImovelAreaLazer(List<AreaLazerDTO> lista, ImovelEntity imovel) {
        try {
            List<ImovelAreaLazerEntity> listaImovelAreaLazer = lista.stream()
                    .map(al -> {
                        AreaLazerEntity areaLazer = entityManager.getReference(AreaLazerEntity.class, al.getArlCodigo());
                        ImovelAreaLazerEntity imovelAreaLazer = new ImovelAreaLazerEntity();
                        imovelAreaLazer.setImovel(imovel);
                        imovelAreaLazer.setAreaLazer(areaLazer);
                        return imovelAreaLazer;
                    })
                    .toList();

            if (!listaImovelAreaLazer.isEmpty()) {
                dao.saveAll(listaImovelAreaLazer);
            }
        } catch (Exception e) {
            throw new IllegalArgumentException("Erro ao salvar imovel area lazer");
        }
    }
}
