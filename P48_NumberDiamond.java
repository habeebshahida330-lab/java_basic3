public class P48_NumberDiamond {
    public static void main(String[] args) {
        for(int r=1;r<=5;r++){
            for(int s=1;s<=5-r;s++)System.out.print(" ");
            for(int c=r;c<=2*r-1;c++)System.out.print(c);
            for(int c=2*r-2;c>=r;c--)System.out.print(c);
            System.out.println();
        }
    }
}
