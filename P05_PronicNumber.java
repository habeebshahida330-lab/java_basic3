import java.util.Scanner;

public class P05_PronicNumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number: ");
        int n=sc.nextInt(); boolean pronic=false;
        if(n>=0) for(int i=0;i*(i+1)<=n;i++) if(i*(i+1)==n){pronic=true;break;}
        System.out.println(pronic?"Pronic number":"Not a Pronic number"); sc.close();
    }
}
