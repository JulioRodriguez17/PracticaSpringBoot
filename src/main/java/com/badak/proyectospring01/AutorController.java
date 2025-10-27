package com.badak.proyectospring01;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

//http://localhost:8080/autores

@RestController
@RequestMapping("/autores")
public class AutorController {

    @GetMapping
    public List<Autor> obtenerAutores(){
        return crearAutores();
    }

    //http://localhost:8080/autores
    @PostMapping
    public List<Autor> crearAutor(@RequestBody Autor autor){
        List<Autor> autorList = crearAutores();
        autorList.add(autor);
        return autorList;
    }

    @PutMapping
    public Autor actualizarAutor(@RequestBody Autor autor){
        System.out.println("Datos de autor");
        System.out.println(autor.getNombre());
        System.out.println(autor.getApellido());

        return autor;
    }

    public List<Autor> crearAutores(){
        List<Autor> autores = new ArrayList<>();

        Autor autor1 = new Autor();
        autor1.setId(1L);
        autor1.setNombre("Carlos");
        autor1.setApellido("Andrade");
        autor1.setTelefono("123456");

        Autor autor2 = new Autor();
        autor2.setId(2L);
        autor2.setNombre("Pedro");
        autor2.setApellido("Quiroz");
        autor2.setTelefono("789");

        Autor autor3 = new Autor();
        autor3.setId(3L);
        autor3.setNombre("Jose");
        autor3.setApellido("Zapata");
        autor3.setTelefono("963");

        autores.add(autor1);
        autores.add(autor2);
        autores.add(autor3);

        return autores;
    }


}
