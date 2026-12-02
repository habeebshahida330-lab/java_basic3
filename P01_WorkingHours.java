import java.util.Scanner;

public class P01_WorkingHours {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Login hours and minutes: ");
        int lh = sc.nextInt(), lm = sc.nextInt();
        System.out.print("Logout hours and minutes: ");
        int oh = sc.nextInt(), om = sc.nextInt();
        int login = lh * 60 + lm;
        int logout = oh * 60 + om;
        if (logout < login) logout += 24 * 60;
        int minutes = logout - login;
        System.out.println("Working time: " + minutes / 60 + " hours " + minutes % 60 + " minutes");
        sc.close();
    }
}
