import java.util.Scanner;

public class P08_TriangleFromAngles {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Three angles: ");
        int a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt();
        if (a <= 0 || b <= 0 || c <= 0 || a + b + c != 180) System.out.println("Not a valid triangle");
        else if (a == 60 && b == 60 && c == 60) System.out.println("Valid equilateral triangle");
        else if (a == 90 || b == 90 || c == 90) System.out.println("Valid right-angled triangle");
        else if (a == b || b == c || a == c) System.out.println("Valid isosceles triangle");
        else System.out.println("Valid scalene triangle");
        sc.close();
    }
}
