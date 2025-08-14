package br.com.alinef.example.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import br.com.alinef.example.controller.request.CreateArtistRequest;
import br.com.alinef.example.controller.response.CreateArtistResponse;
import br.com.alinef.example.service.ArtistService;

@ExtendWith(MockitoExtension.class)
public class ArtistControllerTest {

    @Mock
    ArtistService artistService;

    @InjectMocks
    ArtistController artistController;
    CreateArtistRequest createArtistRequest;

    CreateArtistResponse createArtistResponse;

    @Test
    public void shouldProcessReturnTheCreatedArtist() {
        createArtistRequest = new CreateArtistRequest("Calcinha Preta", 1995);
        createArtistResponse = new CreateArtistResponse(createArtistRequest.getName(), createArtistRequest.getDebutYear());

        when(artistService.createArtist(any(CreateArtistRequest.class))).thenReturn(createArtistResponse);

        var actualResult = artistController.createArtist(createArtistRequest);

        assertEquals(createArtistRequest.getName(), actualResult.getName());
        assertEquals(createArtistRequest.getDebutYear(), actualResult.getDebutYear());
    }
}
