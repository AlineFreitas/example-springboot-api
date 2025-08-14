package br.com.alinef.example.controller.request;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class CreateArtistRequest {
    private String name;
    private int debutYear;
}
