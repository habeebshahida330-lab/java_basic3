import java.util.Scanner;

public class P07_DataConsumed {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Data in MB and KB: ");
        double mb = sc.nextDouble(), kb = sc.nextDouble();
        double gb = mb / 1024 + kb / (1024 * 1024);
        System.out.printf("Total data: %.4f GB%n", gb);
        sc.close();
    }
}
