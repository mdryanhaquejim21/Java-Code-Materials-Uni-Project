import java.util.Scanner;
public class main {
    public static void main(String[] args){

        // Enhanced switch = A replacement to many else id statements
        //                    (Java14 feature)

        System.out.print("Enter the day: ");
        Scanner scanner = new Scanner(System.in);
        String day = scanner.nextLine();

    switch(day){
        case "Friday" , "Saturday" ->
                System.out.println("It is a weekend");

        case "Sunday" , "Monday" , "Tuesday" , "Wednesday" , "Thursday" ->
                System.out.println("It is a weekday");

        default -> System.out.println(day+" is not a day");
     }

    }
}
