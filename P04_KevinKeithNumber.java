import java.util.ArrayList; import java.util.Scanner;

public class P04_KevinKeithNumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number: ");
        int n=sc.nextInt();
        String s=String.valueOf(n); int k=s.length(); ArrayList<Integer> seq=new ArrayList<>();
        for(char c:s.toCharArray()) seq.add(c-'0');
        boolean found=false;
        for(int i=k;;i++){
            int next=0;
            for(int j=i-k;j<i;j++) next+=seq.get(j);
            seq.add(next);
            if(next==n){found=true;break;} if(next>n)break;
        }
        System.out.println(found?"Keith number":"Not a Keith number"); sc.close();
    }
}
