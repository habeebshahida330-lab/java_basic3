import java.util.Scanner;

public class P06_LargestPrimeDigit {
    static boolean primeDigit(int d){return d==2||d==3||d==5||d==7;}
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number: ");
        int n=Math.abs(sc.nextInt()), largest=-1;
        while(n>0){int d=n%10;if(primeDigit(d)&&d>largest)largest=d;n/=10;}
        System.out.println(largest==-1?"No prime digit":"Largest prime digit: "+largest); sc.close();
    }
}
