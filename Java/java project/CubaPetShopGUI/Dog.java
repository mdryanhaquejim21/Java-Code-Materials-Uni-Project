public class Dog extends Pet {
    private String breed;

    public Dog(String name, int age, String breed) {
        super(name, age, "Dog");
        this.breed = breed;
    }

    public String getBreed() {
        return breed;
    }

    public String getExtraInfo() {
        return breed;
    }
}
 