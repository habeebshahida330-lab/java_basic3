import java.util.Scanner;

public class P09_OvertimePayment {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Hours worked and hourly pay: ");
        double hours = sc.nextDouble(), pay = sc.nextDouble();
        double overtime = Math.max(0, hours - 40);
        double overtimePay = overtime * pay * 1.5;
        double regularHours = Math.min(hours, 40);
        System.out.printf("Overtime payment: ₹%.2f%nTotal payment: ₹%.2f%n", overtimePay, regularHours * pay + overtimePay);
        sc.close();
    }
}
