package br.com.tecnologia.sistema.imovel.service;

import br.com.tecnologia.sistema.imovel.dto.AreaLazerDTO;
import br.com.tecnologia.sistema.imovel.dto.PaginacaoDTO;
import br.com.tecnologia.sistema.imovel.model.AreaLazerEntity;
import br.com.tecnologia.sistema.imovel.repository.AreaLazerRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AreaLazerService {

    @Autowired
    private AreaLazerRepository dao;
    @Autowired
    private ModelMapper modelMapper;

    public List<AreaLazerDTO> getAllPorImvCodigo(Long imvCodigo){
        return dao.getAllPorImvCodigo(imvCodigo);
    }
    public AreaLazerDTO salvarDTO(AreaLazerDTO areaLazerDTO){
        return new AreaLazerDTO(salvar(areaLazerDTO));
    }

    public AreaLazerEntity salvar(AreaLazerDTO areaLazerDTO) {
        try{
            AreaLazerEntity al = modelMapper.map(areaLazerDTO, AreaLazerEntity.class);
            return dao.save(al);
        } catch (Exception e) {
            throw new IllegalArgumentException("Erro ao salvar area lazer");
        }
    }

    public List<AreaLazerDTO> getAll() {
        return dao.getAll();
    }

    public Page<AreaLazerDTO> getAllPaginado(PaginacaoDTO paginacao) {
        Pageable pageable = PageRequest.of(paginacao.getPage(), paginacao.getSize());
        return dao.getAllPaginado(pageable);
    }

    public void delete(Long arlCodigo) {
        Optional.ofNullable(getById(arlCodigo))
                .ifPresentOrElse(
                        dao::delete,
                        () -> {
                            throw new IllegalArgumentException("Erro ao deletar Area lazer");
                        }
                );
    }

    public AreaLazerEntity getById(Long arlCodigo) {
        return dao.findById(arlCodigo).orElseThrow(() -> new IllegalArgumentException("Area lazer não encontrado"));
    }

    public AreaLazerDTO getByIdDTO(Long arlCodigo) {
        return new AreaLazerDTO(getById(arlCodigo));
    }

}
