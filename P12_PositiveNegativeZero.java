import java.util.Scanner;

public class P12_PositiveNegativeZero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        System.out.println(n > 0 ? "Positive" : n < 0 ? "Negative" : "Zero");
        sc.close();
    }
}
