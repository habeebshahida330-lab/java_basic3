import java.util.Scanner;

public class P04_TrailingZeros {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter N: ");
        int n=sc.nextInt(), zeros=0;
        if(n<0) System.out.println("Invalid number");
        else { while(n>=5){ n/=5; zeros+=n; } System.out.println("Trailing zeros: "+zeros); }
        sc.close();
    }
}
