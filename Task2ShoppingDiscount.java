import java.util.Scanner;
public class Task2ShoppingDiscount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double amount = sc.nextDouble();
        boolean premium = sc.nextBoolean();
        int discount = 0;
        int premiumDiscount = 0;
        if (amount < 1000) {
            discount = 0;
        }
        else if (amount < 5000) {
            discount = 10;
        }
        else if (amount < 10000) {
            discount = 20;
        }
        else {
            discount = 30;
        }
        double firstDiscount = amount * discount / 100;
        double afterDiscount = amount - firstDiscount;
        if (premium) {
            premiumDiscount = 5;
        }
        double extraDiscount = afterDiscount * premiumDiscount / 100;
        double finalAmount = afterDiscount - extraDiscount;
        System.out.println("Purchase Amount: " + (int)amount);
        System.out.println("Discount: " + discount + "%");
        System.out.println("Premium Discount: " + premiumDiscount + "%");
        System.out.println("Final Amount: " + (int)finalAmount);
        sc.close();
    }
}
