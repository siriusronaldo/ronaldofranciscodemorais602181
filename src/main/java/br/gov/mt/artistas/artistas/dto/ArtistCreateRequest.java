package br.gov.mt.artistas.artistas.dto;

import br.gov.mt.artistas.artistas.domain.model.ArtistType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ArtistCreateRequest(
        @NotBlank String nome,
        @NotNull ArtistType tipo
) {}
