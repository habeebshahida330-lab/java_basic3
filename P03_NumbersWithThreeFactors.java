import java.util.Scanner;

public class P03_NumbersWithThreeFactors {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter N: ");
        int n=sc.nextInt();
        for(int x=1;x<=n;x++) {
            int count=0;
            for(int d=1;d<=x;d++) if(x%d==0) count++;
            if(count==3) System.out.print(x+" ");
        }
        System.out.println();
        sc.close();
    }
}
