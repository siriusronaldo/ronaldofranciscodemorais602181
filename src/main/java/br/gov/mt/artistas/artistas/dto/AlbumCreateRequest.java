package br.gov.mt.artistas.artistas.dto;

import jakarta.validation.constraints.NotBlank;

public record AlbumCreateRequest(
        @NotBlank String titulo
) {}
