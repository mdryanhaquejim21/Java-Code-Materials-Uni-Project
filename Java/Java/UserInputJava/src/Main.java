import java.util.Scanner;
public class Main {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        System.out.print("Enter is your CGPA: ");
        double cgpa = scanner.nextDouble();

        System.out.print("Are you a student? (true/false): ");
        boolean isStudent = scanner.nextBoolean();



        System.out.println("Hello " + name);
        System.out.println("You're "+ age + " years old");
        System.out.println("Your cgpa is: " + cgpa);
        System.out.println("Student: " + isStudent);

        if(isStudent){
            System.out.println("You're enrolled as a student");
        }
        else{
            System.out.println("You're not enrolled");
        }


        scanner.close();


    }
}
