package Utils;

import Entity.Person;

import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;
import Exception.InvalidLineFormatException;

/**
 * Utility class containing helper methods for filtering and validating Person objects.
 */
public class Utils {

    /**
     * Finds the first person under 25 years old in the specified city
     * @param personsLess25 Is the stream that contains all persons under 25 years old
     * @param city the name of the city to filter by
     */
    public static void findFirstPersonInCity(Stream<Person> personsLess25, String city){
        Optional<Person> persona = personsLess25
                // We need to use .equals() because using == compares object references,
                // while .equals() compares the actual content
                .filter(p -> p.getTown().equals(city))
                .findFirst();

        if(persona.isPresent()){
            Messages.firstPersonCity(persona, city);
        } else{
            Messages.notPersonCity(city);
        }
    }

    /**
     * This method validate the person in order to create a Person object
     * @param linea the line to validate and parse
     * @param nLine the current line number
     * @return a Person object
     * @throws InvalidLineFormatException if the name is empty or if linea doesn´t have 3 params
     */
    public static Person isLineCorrect(String linea, int nLine) throws InvalidLineFormatException {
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

    /**
     * Filter the stream and returns those whose age is between 0 and 25
     * @param persons
     * @return a list of persons filtered for age
     */
    public static List<Person> filterPersonsLess25(Stream<Person> persons){
        List<Person> personsLess25 = persons
                .filter(p -> p.getAge() < Constans.MAX_AGE && p.getAge() > Constans.MIN_AGE).toList();

        return personsLess25;
    }

    /**
     * Filter the list of persons and returns those whose name doesn´t start with A
     * @param persons
     * @return a list of people whose names don´t start with A
     */
    public static List<Person> filterNameStartA(Stream<Person> persons){
        List<Person> personsWithoutA = persons
                // I added toUpperCase() here because I used "A" in the startsWith() method.
                // If I hadn’t added this method, lowercase names wouldn’t appear in the result list.
                .filter(p -> !p.getName().toUpperCase().startsWith("A")).toList();

        return personsWithoutA;
    }


}
