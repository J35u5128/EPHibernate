package org.example;

import java.util.List;
import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        DataService dataService = new DataService();

        System.out.println("--- Añadir una pelicula ---");
        Pelicula nuevaPelicula = new Pelicula("Gru, mi villano favorito");
        dataService.savePelicula(nuevaPelicula);

        System.out.println("\n--- Opiniones del usuario 'user1@example.com' ---");
        List<Opinion> opinionsByEmail = dataService.findOpinionByEmail("user1@example.com");
        if (opinionsByEmail.isEmpty()) {
            System.out.println("No se encontraron opiniones para el email especificado.");
        } else {
            opinionsByEmail.forEach(System.out::println);
        }

        System.out.println("--- Añadir opinión de Inception ---");
        Optional<Pelicula> peliculaAvalorar = dataService.findPeliculaById(1);
        peliculaAvalorar.ifPresentOrElse(pelicula -> {
            Opinion nuevaOpinion = new Opinion("¡Me encantó esta película! Muy recomendable.", "d0m1ng0car1sm0n1a@email.com", 9, pelicula);
            dataService.saveOpinion(nuevaOpinion);
        }, () -> {
            System.out.println("No se encontró la película con ID 1 para añadir la opinión.");
        });

        System.out.println("\n--- Peliculas con baja puntuacion (<= 3) ---");
        List<Pelicula> peliculasBajaPuntuacion = dataService.findPeliculasConBajaPuntuacion();
        if (peliculasBajaPuntuacion.isEmpty()) {
            System.out.println("No hay peliculas con baja puntuacion.");
        } else {
            peliculasBajaPuntuacion.forEach(System.out::println);
        }

        HibernateUtil.shutdown();
    }
}