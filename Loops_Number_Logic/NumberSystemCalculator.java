import java.util.Scanner;

public class NumberSystemCalculator {
    static String convert(int number, int base) {
        String digits = "0123456789ABCDEF";
        if (number == 0) return "0";
        String result = "";
        while (number > 0) {
            result = digits.charAt(number % base) + result;
            number /= base;
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a non-negative decimal number: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Invalid number.");
        } else {
            System.out.println("Binary: " + convert(n, 2));
            System.out.println("Octal: " + convert(n, 8));
            System.out.println("Hexadecimal: " + convert(n, 16));
        }
        sc.close();
    }
}
