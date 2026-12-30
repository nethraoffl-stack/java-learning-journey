import java.util.Scanner;
public class Day06_ShoppingDiscountCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter customer name:");
        String name=sc.nextLine();
        System.out.println("Enter purchase amount:");
        int amount=sc.nextInt();
        System.out.println("Premium member? (1 = Yes, 0 = No):");
        int answer=sc.nextInt();
        double discount;
        double total;
        if (amount>=1000){
            if (answer==1){
                discount=amount*0.2;
                total=amount-discount;
            }
            else{
                discount=amount*0.1;
                total=amount-discount;
            }
        }
        else{
            discount=0;
            total=amount;
        }
        System.out.println("------ SHOPPING BILL ------");
        System.out.println("Customer Name:"+name);
        System.out.println("Purchase Amount:"+amount);
        System.out.println("Discount:"+discount);
        System.out.println("Total Bill:"+total);
        System.out.println("------------------------------");
        sc.close();
    }
}
