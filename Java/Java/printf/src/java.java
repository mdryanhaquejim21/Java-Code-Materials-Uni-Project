public class java {
    public static void main(String[] args){

        // printf() = is a method used to format output
        // %[flags][width][.precision][specifier-character]

        String name = "Spongebob";
        char firstLetter = 'S';
        int age = 30;
        float height = 64.5f;
        boolean isEmployee = true;

        System.out.printf("Hello %s",name);
        System.out.printf("\nYour name starts with a %c",firstLetter);
        System.out.printf("\nYou are %d years old",age);
        System.out.printf("\nYou are %f inches tall",height);

    }
}
