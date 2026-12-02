import java.util.Scanner;

public class P03_DisariumNumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number: ");
        int n=sc.nextInt(), temp=n, digits=String.valueOf(n).length(), sum=0;
        int[] d=new int[digits];
        for(int i=digits-1;i>=0;i--){d[i]=temp%10;temp/=10;}
        for(int i=0;i<digits;i++) sum+=Math.pow(d[i],i+1);
        System.out.println(sum==n?"Disarium number":"Not a Disarium number"); sc.close();
    }
}
