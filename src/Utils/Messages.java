package Utils;

import Entity.Person;

import java.util.Optional;

/**
 * Utility class for displaying various messages related to person filtering and data processing.
 */
public class Messages {

    /**
     * Prints a message indicating that the following persons do not have names starting with 'A'.
     */
    public static void personsWithoutA(){
        System.out.println("\nPersons whose names don’t start with A: ");
    }

    /**
     * Displays the total number of persons.
     *
     * @param contador the number of persons
     */
    public static void contador(long contador) {
        System.out.println("We have " + contador + " persons");
    }

    /**
     * Prints an error message with the corresponding line number.
     *
     * @param nLine   the line number where the error occurred
     * @param message the error message to display
     */
    public static void error(int nLine, String message){
        System.err.println("Error en línea " + nLine + ": " + message);
    }

    /**
     * Prints the first person from a specified city who is under 25 years old.
     *
     * @param persona is the person found
     * @param city    the name of the city
     */
    public static void firstPersonCity(Optional<Person> persona, String city){
        System.out.println("\nThe first person from " + city + " under 25 years old is: \n " + persona.toString());
    }

    /**
     * Prints a message indicating that no person under 25 years old was found in the specified city.
     *
     * @param city the name of the city
     */
    public static void notPersonCity(String city){
        System.out.println("It is not possible to find a person under 25 years old in:\n " + city);
    }
}
