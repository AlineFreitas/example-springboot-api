package br.com.alinef.example.controller;

import org.springframework.beans.factory.annotation.Autowired;

import br.com.alinef.example.controller.request.CreateArtistRequest;
import br.com.alinef.example.controller.response.CreateArtistResponse;
import br.com.alinef.example.service.ArtistService;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class ArtistController {

    @Autowired
    ArtistService artistService;

    public CreateArtistResponse createArtist(CreateArtistRequest createArtistRequest) {
        return artistService.createArtist(createArtistRequest);
    }
}
