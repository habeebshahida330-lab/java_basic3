import java.util.Scanner;

public class P05_MobileRecharge {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Plans: 1=₹199  2=₹399  3=₹599");
        System.out.print("Choose plan: ");
        int choice = sc.nextInt();
        double base;
        switch (choice) { case 1: base = 199; break; case 2: base = 399; break; case 3: base = 599; break; default: System.out.println("Invalid plan"); sc.close(); return; }
        System.out.print("Tax rate in percent: ");
        double tax = sc.nextDouble();
        double finalAmount = base + base * tax / 100;
        System.out.printf("Final recharge amount: ₹%.2f%n", finalAmount);
        sc.close();
    }
}
