import java.util.Scanner;
public class Day09_MultiplicationTableGenerator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int number=sc.nextInt();
        System.out.println("Enter table limit:");
        int limit=sc.nextInt();
        System.out.println("------ MULTIPLICATION TABLE ------");
        for (int i=1;i<=limit;i++){
            System.out.println(number+"x"+i+"="+number*i);
        }
        sc.close();
    }
}
