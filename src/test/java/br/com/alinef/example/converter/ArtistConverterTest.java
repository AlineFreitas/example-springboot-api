package br.com.alinef.example.converter;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import br.com.alinef.example.controller.request.CreateArtistRequest;

public class ArtistConverterTest {

    @Test
    void shouldConvertCreateArtistRequestToArtistEntity() {
        var request = new CreateArtistRequest("Calcinha Preta", 1995);
        var result = ArtistConverter.toArtistEntity(request);

        assertEquals(request.getName(), result.getName());
        assertEquals(request.getDebutYear(), result.getDebutYear());
    }
}
