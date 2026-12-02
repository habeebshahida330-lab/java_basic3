import java.util.Scanner;

public class P06_PercentageIncrease {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Old price and new price: ");
        double oldPrice = sc.nextDouble(), newPrice = sc.nextDouble();
        if (oldPrice == 0) System.out.println("Old price cannot be zero.");
        else System.out.printf("Percentage increase: %.2f%%%n", (newPrice - oldPrice) * 100 / oldPrice);
        sc.close();
    }
}
