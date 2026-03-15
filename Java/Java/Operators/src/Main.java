public class Main {
    public static void main(String[] args){

        // Arithmetic Operators

        int x = 10;
        int y = 3;
        int z;

        // z = x + y;
        // z = x - y;
        // z = x * y;
        // z = x / y;
         z = x % y;

        System.out.println(z);



        // Argument Assignment Operators

        x = 17;
        y = 3;

        x += y;
        // x -= y;
        // x */ y;
        // x /= y;
        // x %= y;
        System.out.println(x);



        // Increment and Decrement Operators

        x = 1;
        x++;  // x = x+1
        System.out.println("after post increment: " + x);
        ++x;  // x = 1+x
        System.out.println("after pre increment: " + x);


    }
}
