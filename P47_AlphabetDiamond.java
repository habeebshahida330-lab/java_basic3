public class P47_AlphabetDiamond {
    public static void main(String[] args) {
        for(int r=1;r<=5;r++){for(int c=0;c<r;c++)System.out.print((char)('A'+c));System.out.println();}
        for(int r=4;r>=1;r--){for(int c=0;c<r;c++)System.out.print((char)('A'+c));System.out.println();}
    }
}
