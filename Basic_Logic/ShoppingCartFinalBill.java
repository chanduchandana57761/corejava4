import java.util.Scanner;

public class ShoppingCartFinalBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double subtotal = 0;

        for (int i = 1; i <= 5; i++) {
            System.out.print("Enter price of product " + i + ": ");
            double price = sc.nextDouble();
            System.out.print("Enter quantity: ");
            int quantity = sc.nextInt();
            subtotal += price * quantity;
        }

        double gst = subtotal * 0.18;
        double discount = 0;
        if (subtotal > 3000) {
            discount = subtotal * 0.05;
        }

        double finalBill = subtotal + gst - discount;
        System.out.println("Subtotal: Rs." + subtotal);
        System.out.println("GST (18%): Rs." + gst);
        System.out.println("Discount: Rs." + discount);
        System.out.println("Final bill: Rs." + finalBill);
        sc.close();
    }
}
