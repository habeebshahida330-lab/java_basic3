import java.util.Scanner;

public class P08_AttendancePercentage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Classes attended and conducted: ");
        int attended = sc.nextInt(), conducted = sc.nextInt();
        if (conducted <= 0) System.out.println("Conducted classes must be positive.");
        else System.out.printf("Attendance percentage: %.2f%%%n", attended * 100.0 / conducted);
        sc.close();
    }
}
