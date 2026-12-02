import java.util.Scanner;

public class P03_ShippingCharge {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Parcel weight in kg: ");
        double w = sc.nextDouble();
        int charge;
        if (w <= 0) charge = -1;
        else if (w <= 1) charge = 50;
        else if (w <= 5) charge = 100;
        else if (w <= 10) charge = 200;
        else charge = 300;
        if (charge < 0) System.out.println("Invalid weight");
        else System.out.println("Shipping charge: ₹" + charge);
        sc.close();
    }
}
