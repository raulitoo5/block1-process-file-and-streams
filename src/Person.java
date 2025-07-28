import java.util.Optional;

public class Person {
    private String name;
    private String town;
    private Integer age;

    public Person() {
    }

    // I need to add "throws Exception" to this method because the validate method uses exceptions.
    public Person(String name, String town, Integer age) throws Exception {
        this.name = name;
        this.town = town;
        this.age = age;

        validate();
    }

    // I created this method to check that the parameters are correct
    private void validate() throws Exception{
        if(this.name == null){
            throw new Exception("Name must not be null");
        }

        if(this.age == null){
            this.age = 0;
        }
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
        return "Person{" +
                "name='" + name + '\'' +
                ", town='" + town + '\'' +
                ", age=" + age +
                '}';
    }
}
