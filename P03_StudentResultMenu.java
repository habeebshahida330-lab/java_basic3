import java.util.Scanner;

public class P03_StudentResultMenu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter five marks: ");
        int sum = 0;
        for (int i=0;i<5;i++) sum += sc.nextInt();
        System.out.println("1 Total  2 Average  3 Grade");
        System.out.print("Choose: ");
        int choice=sc.nextInt();
        switch (choice) {
            case 1: System.out.println("Total: "+sum); break;
            case 2: System.out.printf("Average: %.2f%n", sum/5.0); break;
            case 3:
                double avg=sum/5.0;
                char grade=avg>=90?'A':avg>=75?'B':avg>=60?'C':avg>=40?'D':'F';
                System.out.println("Grade: "+grade); break;
            default: System.out.println("Invalid choice");
        }
        sc.close();
    }
}
