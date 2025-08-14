package br.com.alinef.example.controller.request;

public class CreateArtistRequest {
    String name;
    int debutYear;

    public CreateArtistRequest(String name, int debutYear) {
        this.name = name;
        this.debutYear = debutYear;
    }
}
