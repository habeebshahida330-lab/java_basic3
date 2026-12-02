import java.util.Scanner;

public class P03_SplitBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Bill amount and number of people: ");
        double bill = sc.nextDouble();
        int people = sc.nextInt();
        if (people <= 0) System.out.println("Number of people must be positive.");
        else System.out.printf("Share per person: ₹%.2f%n", bill / people);
        sc.close();
    }
}
