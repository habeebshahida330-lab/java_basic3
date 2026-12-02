import java.util.Scanner;

public class P10_NumberInWordsDigits {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n=sc.nextInt();
        if(n==0) { System.out.println("Zero"); sc.close(); return; }
        if(n<0){ System.out.print("Minus "); n=-n; }
        int temp=n, digits=0;
        while(temp>0){ digits++; temp/=10; }
        while(digits>0){
            int divisor=(int)Math.pow(10,digits-1);
            int digit=n/divisor;
            String[] words={"Zero","One","Two","Three","Four","Five","Six","Seven","Eight","Nine"};
            System.out.print(words[digit]+(digits>1?" ":""));
            n%=divisor; digits--;
        }
        System.out.println(); sc.close();
    }
}
