import java.util.Scanner;

public class LoginApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== User Login System ===");
        System.out.print("Username: ");
        String username = scanner.nextLine();
        
        System.out.print("Password: ");
        String password = scanner.nextLine();
        
        if ("admin".equals(username) && "password".equals(password)) {
            System.out.println("\n*** Welcome, " + username + "! ***");
            System.out.println("Login successful.");
        } else {
            System.out.println("\n*** Login Failed ***");
            System.out.println("Invalid username or password.");
        }
        
        scanner.close();
    }
}