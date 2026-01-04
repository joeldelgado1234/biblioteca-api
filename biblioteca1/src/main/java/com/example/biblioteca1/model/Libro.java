package com.example.biblioteca1.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class Libro {
    private Long id;
    private String isbn;
    private String titular;
    private String autor;
    private int anioPublicacion;
    private boolean disponible;

    public Libro(){

    }

    public Libro(Long id, String isbn, String titular, String autor, int anioPublicacion, boolean disponible) {
        this.id = id;
        this.isbn = isbn;
        this.titular = titular;
        this.autor = autor;
        this.anioPublicacion = anioPublicacion;
        this.disponible = disponible;
    }

}
