import java.util.Scanner;
public class Day05_ElectricityBillCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter customer name:");
        String name=sc.nextLine();
        System.out.println("Enter units consumed:");
        int units=sc.nextInt();
        int total;
        int rate;
        if (units<=100){
            total=2*units;
            rate=2;
        }
        else if (units<=200){
            total=3*units;
            rate=3;
        }
        else{
            total=5*units;
            rate=5;
        }
        System.out.println("------ ELECTRICITY BILL ------");
        System.out.println("Customer Name:"+name);
        System.out.println("Units Consumed:"+units);
        System.out.println("Rate per Unit:"+rate);
        System.out.println("Total Bill:"+total);
        System.out.println("------------------------------");
        sc.close();
    }
}
