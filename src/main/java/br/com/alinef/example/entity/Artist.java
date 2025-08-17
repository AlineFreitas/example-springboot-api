package br.com.alinef.example.entity;

import jakarta.persistence.Entity;
import lombok.Builder;
import lombok.Getter;

@Entity
@Getter
@Builder
public class Artist {
    String name;
    int debutYear;
}
