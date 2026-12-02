import java.util.Scanner;

public class P04_FoodOrder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1 Burger-₹120  2 Pizza-₹250  3 Sandwich-₹100  4 Fries-₹80");
        System.out.print("Choose item and quantity: ");
        int item=sc.nextInt(), qty=sc.nextInt();
        int price;
        switch(item) { case 1: price=120; break; case 2: price=250; break; case 3: price=100; break; case 4: price=80; break; default: System.out.println("Invalid item"); sc.close(); return; }
        if(qty<1) System.out.println("Invalid quantity");
        else System.out.println("Total bill: ₹"+(price*qty));
        sc.close();
    }
}
