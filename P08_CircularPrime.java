import java.util.Scanner;

public class P08_CircularPrime {
    static boolean prime(int n){if(n<2)return false;for(int i=2;i*i<=n;i++)if(n%i==0)return false;return true;}
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number: ");
        int n=sc.nextInt(), temp=n; boolean circular=true;
        do { if(!prime(temp)){circular=false;break;} String s=String.valueOf(temp); temp=Integer.parseInt(s.substring(1)+s.charAt(0)); } while(temp!=n);
        System.out.println(circular?"Circular prime":"Not a circular prime"); sc.close();
    }
}
