import java.util.Optional;

public class Person {
    private String name;
    private String town;
    private Integer age;

    public Person() {
    }

    public Person(String name, String town, Integer age){

        this.name = name;
        this.town = town;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTown() {
        return town;
    }

    public void setTown(String town) {
        this.town = town;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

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
