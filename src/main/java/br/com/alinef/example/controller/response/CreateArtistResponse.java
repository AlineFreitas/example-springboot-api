package br.com.alinef.example.controller.response;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class CreateArtistResponse {
    String name;
    int debutYear;
}
