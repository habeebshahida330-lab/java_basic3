import java.util.Scanner;

public class P09_ATMPinAttempts {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        final int PIN=1234;
        int attempts=0;
        while(attempts<3) {
            System.out.print("Enter PIN: ");
            int pin=sc.nextInt();
            if(pin==PIN){ System.out.println("PIN accepted"); sc.close(); return; }
            attempts++;
            System.out.println(attempts<3?"Incorrect PIN. Attempts left: "+(3-attempts):"Card blocked");
        }
        sc.close();
    }
}
