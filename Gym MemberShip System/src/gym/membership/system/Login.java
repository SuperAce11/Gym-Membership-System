package gym.membership.system;

import java.util.Scanner;

public class Login {
    
    private final String username = "admin";
    private final String password = "admin123";

    public boolean authenticate() {
        Scanner scan = new Scanner(System.in);

        System.out.println("=================== LOGIN REQUIRED ===================");

        System.out.print("\n\t   Enter Username: ");
        String user = scan.nextLine();

        System.out.print("\t   Enter Password: ");
        String pass = scan.nextLine();

        if (user.equals(username) && pass.equals(password)) {
            System.out.println("\nLogin successful!\n");
            return true;
        } else {
            System.out.println("\nInvalid username or password!\n");
            return false;
        }
    }
}
