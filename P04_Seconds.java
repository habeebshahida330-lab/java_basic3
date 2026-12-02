import java.util.Scanner;

public class P04_Seconds {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Days, hours and minutes: ");
        int days = sc.nextInt(), hours = sc.nextInt(), minutes = sc.nextInt();
        long seconds = ((long) days * 24 * 60 * 60) + ((long) hours * 60 * 60) + ((long) minutes * 60);
        System.out.println("Total seconds: " + seconds);
        sc.close();
    }
}
