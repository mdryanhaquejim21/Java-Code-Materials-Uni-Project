public class main {
    public static void main(String[] args){

        // .substring() = A method used to extract a portion of a string
        //               .substring(start, end)

        String email = "Bro123@gmail.com";
        String username = email.substring(0,6);
        String domain = email.substring(7,16);

        System.out.print(username);
        System.out.print(domain);
    }
}
