import java.util.Scanner;

public class P10_MultipleOfExactlyOne {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        boolean by4 = n % 4 == 0, by6 = n % 6 == 0;
        System.out.println(by4 ^ by6 ? "Multiple of exactly one of 4 and 6" : "Not a multiple of exactly one of 4 and 6");
        sc.close();
    }
}
