package br.com.alinef.example.controller;

import org.springframework.beans.factory.annotation.Autowired;

import br.com.alinef.example.controller.request.CreateArtistRequest;
import br.com.alinef.example.service.ArtistService;

public class ArtistController {

    @Autowired
    ArtistService artistService;

    public ArtistController(ArtistService artistService) {
        this.artistService = artistService;
    }

    public Object createArtist(CreateArtistRequest createArtistRequest) {
        return artistService.createArtist(createArtistRequest);
    }
}
