public class Cat extends Pet {
    private String color;

    public Cat(String name, int age, String color) {
        super(name, age, "Cat");
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public String getExtraInfo() {
        return color;
    }
}
 