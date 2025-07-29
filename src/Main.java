import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Stream;

import Entity.Person;
import HandleFile.HandleFile;
import Exception.InvalidLineFormatException;
import Utils.Constans;
import Utils.Utils;
import Utils.Messages;

import static Utils.Utils.findFirstPersonInCity;
import static java.lang.Integer.parseInt;

/**
 * Main class of the application.
 * <p>
 * This class is responsible for reading a CSV file with people data,
 * validating each line, and performing various operations:
 * <ul>
 *   <li>Filtering people under 25 years old</li>
 *   <li>Removing people whose names start with 'A'</li>
 *   <li>Finding the first person under 25 from a given city</li>
 * </ul>
 *
 * <p>
 * It uses utility classes from the <code>Utils</code> and <code>HandleFile</code> packages.
 * The file path can be provided through command-line arguments (currently commented out).
 */
public class Main {
    /**
     * Entry point of the program
     * @param args
     */

    public static void main(String[] args) {
        // This code is commented because I don’t have Java installed on my computer yet,
        // so I still can’t execute the program from the terminal.

//         if (args.length == 0) {
//         System.err.println("Debes pasar la ruta del fichero como argumento.");
//         System.exit(1);
//         }

        AtomicInteger lineCounter = new AtomicInteger(0);
        AtomicInteger incorrectLines = new AtomicInteger(0);

        // Opening file
        Stream<String> lines = HandleFile.openFile("personas.csv");
        // For each line I want to create an Entity.Person objetc with these dates and keep
        // it into this array
        List<Person> persons = new ArrayList<>();

        lines
                .forEach(line -> {
                // incrementAndGet increases the value by one and then returns the updated number.
                    int lineNumber = lineCounter.incrementAndGet();
                    try{
                        persons.add(Utils.isLineCorrect(line,lineNumber));
                    }catch (InvalidLineFormatException e){
                        // If this line throws an exception, our counter of invalid lines will be incremented
                        incorrectLines.incrementAndGet();
                        Messages.error(lineNumber, e.getMessage());
                    }
                });

        long contador = persons.size();
        // Other form is with functional programming
        // long contador = persons.stream().count();
        Messages.contador(contador);

        // Exercise 2.2.1. Filtrar personas menores de 25 años
        List<Person> personsLess25 = Utils.filterPersonsLess25(persons.stream());

        System.out.println(personsLess25);

        // Exercise 2.2.2. Eliminar personas cuyo nombre empieza por “A”
        List<Person> personsWithoutA = Utils.filterNameStartA(persons.stream());
        Messages.personsWithoutA();
        personsWithoutA.forEach(System.out::println);

        // Exercise 2.3.3
        // I created a method for these two exercises to avoid repeating code since the same functionality is required.
        // City = Madrid
        findFirstPersonInCity(personsLess25.stream(), Constans.CITY1);

        // Exercise 2.3.4 city = Barcelona
        findFirstPersonInCity(personsLess25.stream(), Constans.CITY2);

    }
}