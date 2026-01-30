import java.util.Scanner;

public class SubStrings {
    public static void main(String[] args){
        //.substrung() = a method used to extract a portion of a string
        //               string.substring(start, end)
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your email: ");

        //String email = "salekinraju@gmail.com";
//        String username = email.substring(0, 10);
//        String domain = email.substring(11, 21); //or we can just write .substring(11);

//        String username = email.substring(0, email.indexOf("@"));
//        String domain = email.substring(email.indexOf("@") + 1); //plus 1 to remove @

//        System.out.println(username);

        String email;
        String domain;
        String username;

        email = scanner.nextLine();

        if(email.contains("@")){
            username = email.substring(0, email.indexOf("@"));
            domain = email.substring(email.indexOf("@") + 1);
            System.out.println("The email is: " + email);
            System.out.println("Username: " + username);
            System.out.println("Domain: " + domain);
        }
        else {
            System.out.println("Email must contain '@'");
        }



        scanner.close();

    }
}
