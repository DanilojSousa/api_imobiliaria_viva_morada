package br.com.tecnologia.sistema.geral.service;

import br.com.tecnologia.sistema.geral.dto.NewsletterDTO;
import br.com.tecnologia.sistema.geral.model.NewsletterEntity;
import br.com.tecnologia.sistema.geral.repository.NewsletterRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class NewsletterService {

    @Autowired
    private NewsletterRepository dao;
    @Autowired
    private ModelMapper modelMapper;

    public NewsletterDTO salvar(NewsletterDTO newsletterDTO) {
        NewsletterEntity newsletter = modelMapper.map(newsletterDTO, NewsletterEntity.class);
        try {
            return new NewsletterDTO(dao.save(newsletter));
        } catch (Exception e) {
            throw new IllegalArgumentException("E-mail já possui cadastro");
        }
    }
    public NewsletterEntity getById(Long nwlCodigo){
        return dao.findById(nwlCodigo).orElse(null);
    }

    public void excluir(Long nwlCodigo) {
        Optional.ofNullable(getById(nwlCodigo))
                .ifPresentOrElse(
                        dao::delete,
                        () -> {
                            throw new IllegalArgumentException("Erro ao deletar newsletter");
                        }
                );
    }
    public List<NewsletterEntity> findAll(){
        return dao.findAll();
    }
}
