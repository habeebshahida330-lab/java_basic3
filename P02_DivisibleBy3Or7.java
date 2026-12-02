import java.util.Scanner;

public class P02_DivisibleBy3Or7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        boolean by3 = n % 3 == 0, by7 = n % 7 == 0;
        if (by3 && by7) System.out.println("Divisible by both 3 and 7");
        else if (by3) System.out.println("Divisible by 3");
        else if (by7) System.out.println("Divisible by 7");
        else System.out.println("Divisible by neither 3 nor 7");
        sc.close();
    }
}
