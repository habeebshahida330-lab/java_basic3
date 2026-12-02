import java.util.Scanner;

public class P10_MinimumNotes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Amount: ₹");
        int amount = sc.nextInt();
        int[] notes = {500, 200, 100, 50, 20, 10, 5, 2, 1};
        if (amount < 0) { System.out.println("Invalid amount."); sc.close(); return; }
        for (int note : notes) {
            int count = amount / note;
            if (count > 0) System.out.println("₹" + note + " : " + count);
            amount %= note;
        }
        sc.close();
    }
}
