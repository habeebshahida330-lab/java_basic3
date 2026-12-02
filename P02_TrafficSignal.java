import java.util.Scanner;

public class P02_TrafficSignal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter signal (RED/YELLOW/GREEN): ");
        String signal = sc.next().toUpperCase();
        switch (signal) {
            case "RED": System.out.println("STOP"); break;
            case "YELLOW": System.out.println("GET READY"); break;
            case "GREEN": System.out.println("GO"); break;
            default: System.out.println("Invalid signal");
        }
        sc.close();
    }
}
