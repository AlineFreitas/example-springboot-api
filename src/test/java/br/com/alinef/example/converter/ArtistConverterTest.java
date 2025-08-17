package br.com.alinef.example.converter;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import br.com.alinef.example.controller.request.CreateArtistRequest;
import br.com.alinef.example.entity.Artist;

public class ArtistConverterTest {

    private static final int ARTIST_DEBUT_YEAR = 1995;
    private static final String ARTIST_NAME = "Calcinha Preta";

    @Test
    void shouldConvertCreateArtistRequestToArtistEntity() {
        var request = new CreateArtistRequest(ARTIST_NAME, ARTIST_DEBUT_YEAR);
        var result = ArtistConverter.toArtistEntity(request);

        assertEquals(ARTIST_NAME, result.getName());
        assertEquals(ARTIST_DEBUT_YEAR, result.getDebutYear());
    }

    @Test
    void shouldConvertArtistEntityToCreateArtistResponse() {
        var artist = Artist.builder().debutYear(ARTIST_DEBUT_YEAR).name(ARTIST_NAME).build();
        var result = ArtistConverter.toCreateArtistResponse(artist);

        assertEquals(ARTIST_NAME, result.getName());
        assertEquals(ARTIST_DEBUT_YEAR, result.getDebutYear());
    }
}
