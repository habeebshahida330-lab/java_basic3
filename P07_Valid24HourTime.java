import java.util.Scanner;

public class P07_Valid24HourTime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Hour minute second: ");
        int h = sc.nextInt(), m = sc.nextInt(), s = sc.nextInt();
        boolean valid = h >= 0 && h <= 23 && m >= 0 && m <= 59 && s >= 0 && s <= 59;
        System.out.println(valid ? "Valid time" : "Invalid time");
        sc.close();
    }
}
