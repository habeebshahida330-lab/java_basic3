import java.util.Scanner;

public class P05_RemainingBalance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Money available: ");
        double balance = sc.nextDouble();
        System.out.print("Number of products: ");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            System.out.print("Price of product " + i + ": ");
            balance -= sc.nextDouble();
        }
        System.out.printf("Remaining balance: ₹%.2f%n", balance);
        sc.close();
    }
}
