import java.util.Scanner;

public class P01_MultiplicationTableDescending {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number: ");
        int n=sc.nextInt();
        for(int i=10;i>=1;i--) System.out.println(n+" x "+i+" = "+(n*i));
        sc.close();
    }
}
