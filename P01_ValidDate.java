import java.util.Scanner;

public class P01_ValidDate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Day month year: ");
        int d = sc.nextInt(), m = sc.nextInt(), y = sc.nextInt();
        boolean leap = (y % 400 == 0) || (y % 4 == 0 && y % 100 != 0);
        int[] days = {31, leap ? 29 : 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        boolean valid = y >= 1 && m >= 1 && m <= 12 && d >= 1 && d <= days[m - 1];
        System.out.println(valid ? "Valid date" : "Invalid date");
        sc.close();
    }
}
