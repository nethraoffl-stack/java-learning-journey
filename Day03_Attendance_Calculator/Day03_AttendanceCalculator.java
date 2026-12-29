public class Day03_AttendanceCalculator {
      public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter student name:");
        String name=sc.nextLine();
        System.out.println("Enter total working days:");
        int days=sc.nextInt();
        System.out.println("Enter days present:"); 
        int days_present=sc.nextInt();
       double attendance = ((double) days_present / days) * 100;
        int absent=days - days_present;
        System.out.println("------ ATTENDANCE REPORT ------");
        System.out.println("Student Name:"+name);
        System.out.println("Total Working Days:"+days);        
        System.out.println("Days Present:"+days_present);         
        System.out.println("Days Absent:"+absent);
        System.out.println("Attendance Percentage:"+attendance);
        System.out.println("-------------------------------");
        sc.close();
    }
}
