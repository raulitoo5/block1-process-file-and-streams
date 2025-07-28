import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Stream;

import static java.lang.Integer.parseInt;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void findFirstPersonInCity(Stream<Person> personsMore25, String city){
        Optional<Person> persona = personsMore25
                // We need to use .equals() because using == compares object references,
                // while .equals() compares the actual content
                .filter(p -> p.getTown().equals(city))
                .findFirst();

        if(persona.isPresent()){
            System.out.println("\nThe first person from " + city + " under 25 years old is: \n " + persona.toString());
        } else{
            System.out.println("It is not possible to find a person under 25 years old in:\n " + city);
        }
    }

    public static Person isPersonCorrect(String linea, int nLine) throws InvalidLineFormatException {
        // We have to put -1 to consider empty fields at the end.
        // If we have "Raul::12" and we use split(":", -1), the result will be ["Raul", "", "12"].
        // If we don’t put anything, the result will be ["Raul", "12"].

        String[] parts = linea.split(":", -1);

        // The length of the array `parts` must be three if the line is in a valid format,
        // because we used split(":", -1).
        if (parts.length != 3) {
            throw new InvalidLineFormatException("// Incorrect number of arguments. It must be between 1 and 3", nLine);
        }

        String name = parts[0].trim();
        if (name.isEmpty()) {
            throw new InvalidLineFormatException("The argument 'name' is mandatory and it’s empty", nLine);
        }

        String town = "";
        int age = 0;

        // We need this check because if we access parts[1] and, for example, this line doesn’t have
        // even 1 argument, our program will stop.
        if (parts.length > 1) {
            town = parts[1].trim();
        }

        if (parts.length > 2) {
            String ageStr = parts[2].trim();
            if (!ageStr.isEmpty()) {
                try {
                    age = Integer.parseInt(ageStr);
                } catch (NumberFormatException e) {
                    throw new InvalidLineFormatException("Not valid age",nLine);
                }
            }
        }
        return new Person(name, town, age);
    }


    public static void main(String[] args) {
        // This code is commented because I don’t have Java installed on my computer yet,
        // so I still can’t execute the program from the terminal.

//        if (args.length == 0) {
//            System.err.println("Debes pasar la ruta del fichero como argumento.");
//            System.exit(1);
//        }

        AtomicInteger lineCounter = new AtomicInteger(0);
        AtomicInteger incorrectLines = new AtomicInteger(0);

        // Opening file
        Stream<String> lines = HandleFile.openFile("Personas.csv");
        // For each line I want to create a Person objetc with these dates and keep
        // it into this array
        List<Person> persons = new ArrayList<>();

        lines
                .forEach(line -> {
                    int lineNumber = lineCounter.incrementAndGet();
                    try{
                        persons.add(isPersonCorrect(line,lineNumber));
                    }catch (InvalidLineFormatException e){
                        // If this line throws an exception, our counter of invalid lines will be incremented
                        incorrectLines.incrementAndGet();
                        System.err.println("Error en línea " + lineNumber + ": " + e.getMessage());
                    }
                });


        // Other form would be creating a method in which we check if the person object
        // is correct
        Stream<String> lines2 = HandleFile.openFile("Personas.csv");


        long contador = persons.size();
        // Other form is with functional programming
//         long contador = persons.stream().count();
        System.out.println("We have " + contador + " persons");

        // Exercise 2.2.1. Filtrar personas menores de 25 años
        List<Person> personsLess25 = persons.stream()
                .filter(p -> p.getAge() < 25 && p.getAge() > 0).toList();

        System.out.println(personsLess25);

        // Exercise 2.2.2. Eliminar personas cuyo nombre empieza por “A”
        List<Person> personsWithoutA = persons.stream()
                // I added toUpperCase() here because I used "A" in the startsWith() method.
                // If I hadn’t added this method, lowercase names wouldn’t appear in the result list.
                .filter(p -> !p.getName().toUpperCase().startsWith("A")).toList();
        System.out.println("\nPersons whose names don’t start with A: ");
        personsWithoutA.forEach(System.out::println);

        // Exercise 2.3.3
        // I created a method for these two exercises to avoid repeating code since the same functionality is required.

        // City = Madrid
        findFirstPersonInCity(personsLess25.stream(), "Madrid");

        // Exercise 2.3.4 city = Barcelona
        findFirstPersonInCity(personsLess25.stream(), "Barcelona");

    }
}