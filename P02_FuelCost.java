import java.util.Scanner;

public class P02_FuelCost {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Distance, mileage (km/l), fuel price: ");
        double distance = sc.nextDouble(), mileage = sc.nextDouble(), price = sc.nextDouble();
        if (mileage <= 0) System.out.println("Mileage must be greater than zero.");
        else System.out.printf("Fuel cost: ₹%.2f%n", distance / mileage * price);
        sc.close();
    }
}
