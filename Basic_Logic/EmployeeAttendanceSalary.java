import java.util.Scanner;

public class EmployeeAttendanceSalary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter monthly salary: ");
        double salary = sc.nextDouble();
        System.out.print("Enter total working days: ");
        int workingDays = sc.nextInt();
        System.out.print("Enter days present: ");
        int presentDays = sc.nextInt();

        if (salary < 0 || workingDays <= 0 || presentDays < 0 || presentDays > workingDays) {
            System.out.println("Invalid input.");
        } else {
            double payableSalary = (salary / workingDays) * presentDays;
            System.out.println("Payable salary: Rs." + payableSalary);
        }
        sc.close();
    }
}
