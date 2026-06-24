import java.util.Scanner;

public class LoginSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String correctUsername = "vyshu";
        String correctPassword = "1234";

        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        System.out.println("Username Entered: " + username);
System.out.println("Password Entered: " + password);

        if (username.equals(correctUsername) &&
            password.equals(correctPassword)) {
            System.out.println("Login Successful!");
        } else {
            System.out.println("Invalid Username or Password!");
        }

        sc.close();
    }
} 




