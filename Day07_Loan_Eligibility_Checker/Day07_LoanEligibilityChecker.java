import java.util.Scanner;
public class Day07_LoanEligibilityChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter customer name:");
        String name=sc.nextLine();
        System.out.println("Enter age:");
        int age=sc.nextInt();
        System.out.println("Enter monthly salary:");
        int salary=sc.nextInt();
        System.out.println("Enter credit score:");
        int credit=sc.nextInt();
        String eligible;
        String Loan_type;
        if (age>=21){
            if (salary>=25000){
                if (salary>=50000){
                    eligible="Loan can be granted.";
                    Loan_type="Premium";
                }
                else{
                    eligible="Loan can be granted.";
                    Loan_type="Regular";
                }
                if (credit>=700){
                    eligible="Loan can be granted.";
                }
                else{
                    eligible="Loan can't be granted.";
                    Loan_type="None";
                }
            }
            else{
                eligible="Loan can't be granted.";
                Loan_type="None";
            }
        }
        else{
            eligible="Loan can't be granted.";
            Loan_type="None";
        }
        System.out.println("------ LOAN ELIGIBILITY REPORT ------");
        System.out.println("Customer Name:"+name);
        System.out.println("Eligibility:"+eligible);
        System.out.println("Loan type:"+Loan_type);
        sc.close();
    }
}
