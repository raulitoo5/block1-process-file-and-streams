package Entity;

/**
 * Represents a person with a name, town, and age.
 * <p>
 * This class is used as a basic data model throughout the application.
 * If age or town is not properly set, it will return "Unknown" in the string representation.
 */
public class Person {
    private String name;
    private String town;
    private Integer age;

    /**
     * Default constructor.
     * Initializes a person with null fields.
     */
    public Person() {
    }

    /**
     * Constructs a person with the specified name, town, and age.
     *
     * @param name The person's name.
     * @param town The town the person lives in.
     * @param age  The person's age.
     */
    public Person(String name, String town, Integer age){

        this.name = name;
        this.town = town;
        this.age = age;
    }

    /**
     * Gets the name of the person.
     *
     * @return The person's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the person.
     *
     * @param name The new name.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the town where the person lives.
     *
     * @return The person's town.
     */
    public String getTown() {
        return town;
    }

    /**
     * Sets the town where the person lives.
     *
     * @param town The new town.
     */
    public void setTown(String town) {
        this.town = town;
    }

    /**
     * Gets the person's age.
     *
     * @return The person's age as an integer.
     */
    public int getAge() {
        return age;
    }

    /**
     * Sets the person's age.
     *
     * @param age The new age.
     */
    public void setAge(int age) {
        this.age = age;
    }

    /**
     * Returns a string representation of the person.
     * <p>
     * If the age is 0 or less, it will be shown as "Unknown".
     * If the town is empty, it will also be shown as "Unknown".
     *
     * @return A formatted string with the person's information.
     */
    @Override
    public String toString() {
        String ageAux = "Unknow";
        String townAux = "Unknow";

        // If age is 0 or less than 0, it will be "Unknow"
        if(this.age > 0)
            ageAux = age.toString();

        if(!this.town.isEmpty()){
            townAux = town;
        }

        return "Name={" + name + '}' +
                ", town={" + townAux + '}' +
                ", age={" + ageAux +
                '}';
    }
}
