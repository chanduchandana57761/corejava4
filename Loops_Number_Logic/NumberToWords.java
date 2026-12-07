import java.util.Scanner;

public class NumberToWords {
    static String[] ones = {"Zero", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine"};
    static String[] teens = {"Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"};
    static String[] tens = {"", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"};

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a three-digit number (0-999): ");
        int n = sc.nextInt();

        if (n < 0 || n > 999) {
            System.out.println("Invalid number.");
        } else if (n == 0) {
            System.out.println("Zero");
        } else {
            if (n >= 100) {
                System.out.print(ones[n / 100] + " Hundred ");
                n %= 100;
            }
            if (n >= 10 && n <= 19) {
                System.out.print(teens[n - 10]);
            } else {
                if (n >= 20) {
                    System.out.print(tens[n / 10] + " ");
                }
                if (n % 10 != 0) {
                    System.out.print(ones[n % 10]);
                }
            }
        }
        sc.close();
    }
}
