package com.example.biblioteca1.controller;

import com.example.biblioteca1.model.Libro;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
public class BibliotecaController {

    private List<Libro> libros=new ArrayList<>();

    public BibliotecaController(){
        libros.add(new Libro(1L, "978-3-16-148410-0", "Cien Años de Soledad", "Gabriel García Márquez", 1967, true));
        libros.add(new Libro(2L, "978-0-14-044913-6", "Crimen y Castigo", "Fiódor Dostoyevski", 1866, true));
        libros.add(new Libro(3L, "978-0-7432-7356-5", "El Gran Gatsby", "F. Scott Fitzgerald", 1925, false));
        libros.add(new Libro(4L, "978-0-452-28423-4", "1984", "George Orwell", 1949, true));

    }

    @GetMapping("/libros")
    public ResponseEntity<List<Libro>>obtenerLibros() {
        return ResponseEntity.ok(libros);
    }

    @GetMapping("/libros/{id}")
    public ResponseEntity<Libro>obtenerLibroPorId(@PathVariable Long id){
        for(Libro libro : libros){
            if(libro.getId().equals(id)){
                return ResponseEntity.ok(libro);
            }
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<Libro>>buscarLibros(
            @RequestParam String autor,
            @RequestParam(required = false) Integer anio
    ){
        List<Libro>resultado=libros.stream()
                .filter(libro-> libro.getAutor().equalsIgnoreCase(autor))
                .filter(libro -> anio == null || libro.getAnioPublicacion()==anio)
                .collect(Collectors.toList());
        return ResponseEntity.ok(resultado);
    }

    @PostMapping
    public ResponseEntity<Libro>crearLibro(@RequestBody Libro libro){
        libro.setId((long)(libros.size()+1));
        libros.add(libro);
        return ResponseEntity.status(HttpStatus.CREATED).body(libro);
    }
}
