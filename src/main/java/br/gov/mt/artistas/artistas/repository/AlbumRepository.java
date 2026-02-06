package br.gov.mt.artistas.artistas.repository;

import br.gov.mt.artistas.artistas.domain.model.Album;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface AlbumRepository extends JpaRepository<Album, UUID> {
}