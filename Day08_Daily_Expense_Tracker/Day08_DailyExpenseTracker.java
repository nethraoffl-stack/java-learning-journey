import java.util.Scanner;
public class Day08_DailyExpenseTracker{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name:");
        String name=sc.nextLine();
        int total;
        total=0;
        for (int i=1;i<=7;i++){
            System.out.println("Enter expense for Day "+i+":");
            int expense=sc.nextInt();
            total+=expense;
        }
        System.out.println("------ WEEKLY EXPENSE REPORT ------");
        System.out.println("Name:"+name);
        System.out.println("Total expenditure:"+total);
        System.out.println("Average daily expenditure:"+total/7.0);
        sc.close();
    }
}
