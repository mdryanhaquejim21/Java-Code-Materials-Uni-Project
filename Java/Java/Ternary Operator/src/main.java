public class main {
    public static void main(String[] args){
        // ternary operator ? = Return 1 of 2 values if a condition is true

        // variable = (condition) ? ifTrue :ifFalse;

        int score = 70;
        if(score >= 60) {
            System.out.println("Pass");
        }
        else{
            System.out.println("Fail");
        }

        String passOrFail = (score>=60) ? "PASS" : "FAIL";

        System.out.println(passOrFail);
    }
}
