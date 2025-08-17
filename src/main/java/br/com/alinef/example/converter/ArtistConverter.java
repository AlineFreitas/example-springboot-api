package br.com.alinef.example.converter;

import br.com.alinef.example.controller.request.CreateArtistRequest;
import br.com.alinef.example.entity.Artist;

public class ArtistConverter {
    public static Artist toArtistEntity(CreateArtistRequest request) {
        return Artist.builder().debutYear(request.getDebutYear()).name(request.getName()).build();
    }
}
