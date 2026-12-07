import java.util.Scanner;

public class RepeatedNumberPattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        String number = sc.next();

        for (int i = 0; i < number.length(); i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print(number.charAt(i));
            }
            System.out.print(" ");
        }
        sc.close();
    }
}
