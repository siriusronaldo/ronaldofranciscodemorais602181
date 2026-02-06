package br.gov.mt.artistas.artistas.dto;
import br.gov.mt.artistas.artistas.domain.model.ArtistType;
import java.util.UUID;

public record ArtistResponse(
        UUID id,
        String nome,
        ArtistType tipo
) {}
