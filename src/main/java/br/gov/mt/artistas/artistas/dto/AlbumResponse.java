package br.gov.mt.artistas.artistas.dto;
import java.util.UUID;

public record AlbumResponse(
        UUID id,
        String titulo
) {}
