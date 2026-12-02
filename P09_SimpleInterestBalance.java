import java.util.Scanner;

public class P09_SimpleInterestBalance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Principal, annual rate (%%), years: ");
        double principal = sc.nextDouble(), rate = sc.nextDouble();
        int years = sc.nextInt();
        double interest = principal * rate * years / 100;
        System.out.printf("Final balance: ₹%.2f%n", principal + interest);
        sc.close();
    }
}
