import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

import static java.lang.Integer.parseInt;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Stream<String> lines = HandleFile.openFile("Personas.csv");
        // For each linea I want to create a Person objetc with this dates and keep
        // it into an array
        List<Person> persons = new ArrayList<>();
        lines
                .map(linea -> linea.split(":"))
                .forEach(linea -> {
                    try {
                        persons.add(new Person(linea[0], linea[1], parseInt(linea[2])));
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                });

        // If we do that, we must know that a stream can be used only once
        Stream<Person> streamP = persons.stream();
        persons.stream().forEach(System.out::println);
        long contador = persons.stream().count();
        System.out.println("Persona dentor: " + contador);

        List<Person> personsMore25 = persons.stream()
                .filter(p -> p.getAge() > 25 && p.getAge() > 0).toList();

        System.out.println(personsMore25);

        List<Person> personsWithoutA = persons.stream()
                // I added toUpperCase() here because I used "A" in the startsWith() method.
                // If I hadn’t added this method, lowercase names wouldn’t appear in the result list.

                .filter(p -> !p.getName().toUpperCase().startsWith("A")).toList();


        // Exercise 2.3.3
        Optional<Person> persona = personsMore25.stream()
                // We need to use .equals() because using == compares object references,
                // while .equals() compares the actual content

                .filter(p -> p.getTown().equals("Madrid"))
                .findFirst();

        if(persona.isPresent()){
            System.out.println("La primera persona de Madrid con 25 años es: " + persona);
        } else{
            System.out.println("No se encontró ninguna persona menor de 25 años en Madrid");
        }
    }
}