import java.util.Scanner;

public class ArmstrongNumber {
    public static boolean isArmstrong(int number) {
        if (number < 0) return false;
        int digits = String.valueOf(number).length();
        int remaining = number;
        long sum = 0;
        do {
            int digit = remaining % 10;
            sum += integerPower(digit, digits);
            remaining /= 10;
        } while (remaining != 0);
        return sum == number;
    }

    private static long integerPower(int base, int exponent) {
        long result = 1;
        for (int i = 0; i < exponent; i++) result *= base;
        return result;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println(isArmstrong(input.nextInt()) ? "Armstrong" : "Not Armstrong");
    }
}
