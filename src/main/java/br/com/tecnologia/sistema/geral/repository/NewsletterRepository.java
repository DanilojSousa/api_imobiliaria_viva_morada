package br.com.tecnologia.sistema.geral.repository;

import br.com.tecnologia.sistema.geral.model.NewsletterEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface NewsletterRepository extends JpaRepository<NewsletterEntity, Long> {
    Optional<NewsletterEntity> findByNwlEmail(String nwlEmail);
}
