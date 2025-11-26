package app;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {

        // Crear lista de personas
        List<Persona> personas = Arrays.asList(
                new Persona("Juan", 22, "Bogotá"),
                new Persona("María", 17, "Medellín"),
                new Persona("Carlos", 30, "Bogotá"),
                new Persona("Laura", 25, "Cali"),
                new Persona("Ana", 19, "Bogotá")
        );

        // 1. Mostrar únicamente los nombres
        System.out.println("--- Nombres ---");
        personas.forEach(p -> System.out.println(p.getNombre()));

        // 2. Filtrar e imprimir mayores de edad
        System.out.println("\n--- Mayores de edad ---");
        personas.stream()
                .filter(p -> p.getEdad() >= 18)
                .forEach(System.out::println);

        // 3. Lista solo de nombres
        System.out.println("\n--- Lista solo de nombres ---");
        List<String> nombres = personas.stream()
                .map(Persona::getNombre)
                .toList();
        nombres.forEach(System.out::println);

        // 4. Mensaje “Juan vive en Bogotá”
        System.out.println("\n--- Nombre y ciudad ---");
        personas.forEach(p ->
                System.out.println(p.getNombre() + " vive en " + p.getCiudad())
        );

        // 5. Saludo personalizado
        System.out.println("\n--- Saludos ---");
        personas.forEach(p ->
                System.out.println("Hola " + p.getNombre() + ", tienes " + p.getEdad() + " años")
        );

        // 6. Función: persona aleatoria
        Supplier<Persona> personaAleatoria = () -> {
            String[] nombresRand = {"Luis", "Sofía", "Pedro", "Valentina", "Andrés"};
            String[] ciudadesRand = {"Bogotá", "Medellín", "Cali", "Barranquilla"};

            Random r = new Random();

            return new Persona(
                    nombresRand[r.nextInt(nombresRand.length)],
                    10 + r.nextInt(50),
                    ciudadesRand[r.nextInt(ciudadesRand.length)]
            );
        };

        System.out.println("\n--- Persona aleatoria ---");
        System.out.println(personaAleatoria.get());

        // 7. Nombres en mayúsculas
        System.out.println("\n--- Nombres en mayúscula ---");
        personas.stream()
                .map(p -> p.getNombre().toUpperCase())
                .forEach(System.out::println);

        // 8. Personas que viven en Bogotá
        System.out.println("\n--- Personas en Bogotá ---");
        personas.stream()
                .filter(p -> p.getCiudad().equalsIgnoreCase("Bogotá"))
                .forEach(System.out::println);

        // 9. Lista de mensajes “Juan (22 años) es de Bogotá”
        System.out.println("\n--- Mensajes personalizados ---");
        List<String> mensajes = personas.stream()
                .map(p -> p.getNombre() + " (" + p.getEdad() + " años) es de " + p.getCiudad())
                .toList();
        mensajes.forEach(System.out::println);
    }
}
