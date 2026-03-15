public class Main {
    public static void main(String[] args){

           // variable = a reusable container for a value
           //              a variable behaves as if it was the value it contains

        // Primitive = simple value stored directly in memory (stack)
        // Reference = memory address (stack) that point to the (heap)

        // primitive  vs  reference
   //     -------------  ------------
        //    int           string
        //    double        array
        //    char          object
        //    boolean

        // 2 Step to creating a variable
    //     ------------------------------
    // i) Declaration
    // ii) assignment


            int age = 20;
            int year = 2025;
            int quantity = 1;

            System.out.println(age);
            System.out.println(year);
            System.out.println(quantity);



            float taka = .25f;

            System.out.println(taka);
            System.out.println("The taka is: " +taka + " taka");



            double gpa = 4.50;

            System.out.println(gpa);



            char grade = 'A';

            System.out.println(grade);



            boolean isStudent = true;

            if(!isStudent){
                    System.out.println("You're a student");
            }
            else{
                    System.out.println("You're not a student");
            }

            System.out.println(isStudent);



            String name = "DataQuest with Jim";
            String food = "pizza";
            String email = "fake123@gmail.com";
            String car = "Mazda";
            String color = "Blue";

            System.out.println(name);
            System.out.println("Your favourite food is: " + food);
            System.out.println("Your email is: " + email);
            System.out.println("Your " + car +" car," +"the " + color + " one looks so aggressive");

    }
}
