package br.com.alinef.example.controller;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import br.com.alinef.example.controller.request.CreateArtistRequest;
import br.com.alinef.example.service.ArtistService;

@ExtendWith(MockitoExtension.class)
public class ArtistControllerTest {

    @Mock
    ArtistService artistService;

    @InjectMocks
    ArtistController artistController;

    Object result = new Object();


    @Test
    public void shouldProcessReturnTheCreatedArtist() {
        CreateArtistRequest request = new CreateArtistRequest("Calcinha Preta", 1995);
        when(artistService.createArtist(request)).thenReturn(result);

        var actualResult = artistController.createArtist(request);

        assertNotNull(actualResult);
    }
}
