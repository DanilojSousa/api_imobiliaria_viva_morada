package br.com.tecnologia.sistema.configuracao;

import br.com.tecnologia.sistema.util.Util;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.time.Instant;
import java.time.temporal.ChronoUnit;

@Component
public class CacheCleanerTask {

    // Caminho do cache (ajuste se usar dentro de static/)
    private static final Path CACHE_DIR = Util.CACHE_DIR; // raiz do projeto

    // Executa 1 vez por dia (à meia-noite)
    @Scheduled(cron = "0 0 0 * * ?")
    public void limparCacheAntigo() {
        try {
            if (!Files.exists(CACHE_DIR)) {
                return;
            }

            Instant limite = Instant.now().minus(30, ChronoUnit.DAYS);

            Files.walkFileTree(CACHE_DIR, new SimpleFileVisitor<>() {
                @Override
                public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
                    if (attrs.lastModifiedTime().toInstant().isBefore(limite)) {
                        Files.delete(file);
                        System.out.println("Cache removido: " + file);
                    }
                    return FileVisitResult.CONTINUE;
                }
            });
        } catch (Exception e) {
            System.err.println("Erro ao limpar cache: " + e.getMessage());
        }
    }
}