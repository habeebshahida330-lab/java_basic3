import java.util.Scanner;

public class P06_QuadraticRoots {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Coefficients a b c: ");
        double a = sc.nextDouble(), b = sc.nextDouble(), c = sc.nextDouble();
        if (a == 0) { System.out.println("Not a quadratic equation"); sc.close(); return; }
        double d = b * b - 4 * a * c;
        if (d > 0) System.out.println("Two distinct real roots");
        else if (d == 0) System.out.println("Equal real roots");
        else System.out.println("Imaginary roots");
        sc.close();
    }
}
