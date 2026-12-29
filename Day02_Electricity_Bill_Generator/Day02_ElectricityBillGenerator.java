import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter customer name:");
        String name = sc.nextLine();

        System.out.println("Enter units consumed:");
        int units = sc.nextInt();

        int total = units * 5;

        System.out.println("------ ELECTRICITY BILL ------");
        System.out.println("Customer Name: " + name);
        System.out.println("Units Consumed: " + units);
        System.out.println("Rate per Unit: Rs. 5");
        System.out.println("Total Bill: Rs. " + total);
        System.out.println("------------------------------");

        sc.close();
    }
}
