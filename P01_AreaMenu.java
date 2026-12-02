import java.util.Scanner;

public class P01_AreaMenu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1 Square  2 Circle  3 Rectangle  4 Trapezium");
        System.out.print("Choose: ");
        int choice = sc.nextInt();
        switch (choice) {
            case 1: System.out.print("Side: "); double s=sc.nextDouble(); System.out.printf("Area: %.2f%n", s*s); break;
            case 2: System.out.print("Radius: "); double r=sc.nextDouble(); System.out.printf("Area: %.2f%n", Math.PI*r*r); break;
            case 3: System.out.print("Length breadth: "); double l=sc.nextDouble(), b=sc.nextDouble(); System.out.printf("Area: %.2f%n", l*b); break;
            case 4: System.out.print("Base1 base2 height: "); double x=sc.nextDouble(), y=sc.nextDouble(), h=sc.nextDouble(); System.out.printf("Area: %.2f%n", (x+y)*h/2); break;
            default: System.out.println("Invalid choice");
        }
        sc.close();
    }
}
