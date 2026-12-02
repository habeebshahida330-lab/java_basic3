import java.util.Scanner;

public class P07_SumOfPrimeFactors {
    static boolean prime(int n){if(n<2)return false;for(int i=2;i*i<=n;i++)if(n%i==0)return false;return true;}
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number: ");
        int n=sc.nextInt(), sum=0;
        for(int p=2;p<=n;p++) if(n%p==0 && prime(p)) sum+=p;
        System.out.println("Sum of distinct prime factors: "+sum); sc.close();
    }
}
