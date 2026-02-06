package br.gov.mt.artistas.artistas.repository;

import br.gov.mt.artistas.artistas.domain.model.Artist;
import br.gov.mt.artistas.artistas.domain.model.ArtistType;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Pageable;

//import java.awt.print.Pageable;
import java.util.UUID;

public interface ArtistRepository extends JpaRepository<Artist, UUID> {
    Page<Artist> findByTipo(ArtistType tipo, Pageable pageable);
    Page<Artist> findByNomeContainingIgnoreCase(String nome, Pageable pageable);
}
