import java.util.Scanner;
public class Day04_PassFailCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter student name:");
        String name=sc.nextLine();
        System.out.println("Enter marks:");
        int marks=sc.nextInt();
        String result;
        if (marks>=40){
            result="PASS";
        }
        else{
           result="FAIL";
        }
        System.out.println("------ EXAM RESULT ------");
        System.out.println("Student Name:"+name);
        System.out.println("Marks:"+marks);
        System.out.println("Result:"+result);
        System.out.println("-------------------------");
        sc.close();
    }
}
