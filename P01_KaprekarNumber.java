import java.util.Scanner;

public class P01_KaprekarNumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number: ");
        int n=sc.nextInt();
        long square=(long)n*n;
        int digits=String.valueOf(square).length();
        boolean kap=false;
        for(int i=1;i<digits;i++){
            int divisor=(int)Math.pow(10,i);
            int left=(int)(square/divisor), right=(int)(square%divisor);
            if(right>0 && left+right==n) kap=true;
        }
        if(n==1) kap=true;
        System.out.println(kap?"Kaprekar number":"Not a Kaprekar number"); sc.close();
    }
}
