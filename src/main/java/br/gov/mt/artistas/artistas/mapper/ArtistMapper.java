package br.gov.mt.artistas.artistas.mapper;

import br.gov.mt.artistas.artistas.domain.model.Artist;
import br.gov.mt.artistas.artistas.dto.ArtistResponse;
import org.springframework.stereotype.Component;

@Component
public class ArtistMapper {

    public ArtistResponse toResponse(Artist artist) {
        return new ArtistResponse(
                artist.getId(),
                artist.getNome(),
                artist.getTpo()
        );
    }
}
