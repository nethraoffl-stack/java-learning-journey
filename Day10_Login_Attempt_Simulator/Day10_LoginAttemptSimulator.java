import java.util.Scanner;
public class Day10_LoginAttemptSimulator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("------ LOGIN SIMULATOR ------");
        int attempts = 0;
        String username = "";
        String password="";
        while (!username.equals("student") && !password.equals("java123")) {
            System.out.println("Enter username:");
            username = sc.nextLine();
            System.out.println("Enter password:");
            password = sc.nextLine();
            attempts++;
            if (username.equals("student") || password.equals("java123")) {
                System.out.println("Login successful!\n"+"\n" +"Welcome, student!");
            }
            else {
                System.out.println("Incorrect credentials. Try again.");
            }
        }
        System.out.println("Total attempts: " + attempts);
        sc.close();
    }
}
