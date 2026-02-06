package br.gov.mt.artistas.artistas.mapper;

import br.gov.mt.artistas.artistas.dto.AlbumResponse;
import br.gov.mt.artistas.artistas.domain.model.Album;
import org.springframework.stereotype.Component;

@Component
public class AlbumMapper {

    public AlbumResponse toResponse(Album album) {
        return new AlbumResponse(
                album.getId(),
                album.getTitulo()
        );
    }
}
