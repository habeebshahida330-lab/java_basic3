import java.util.Scanner;

public class P02_SmithNumber {
    static int digitSum(int n){ int s=0; while(n>0){s+=n%10;n/=10;} return s; }
    static boolean prime(int n){ if(n<2)return false; for(int i=2;i*i<=n;i++)if(n%i==0)return false; return true; }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number: ");
        int n=sc.nextInt(), original=n;
        if(n<4 || prime(n)){System.out.println("Not a Smith number");sc.close();return;}
        int sum=0, temp=n;
        for(int p=2;p*p<=temp;p++) if(prime(p)) while(temp%p==0){sum+=digitSum(p);temp/=p;}
        if(temp>1) sum+=digitSum(temp);
        System.out.println(digitSum(original)==sum?"Smith number":"Not a Smith number"); sc.close();
    }
}
