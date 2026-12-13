import java.util.Scanner;

public class PowerOfNumber {
    private static double power(double x, long n) {
        if (n == 0) return 1;
        double half = power(x, n / 2);
        double result = half * half;
        return n % 2 == 0 ? result : result * x;
    }

    public static double power(double x, int n) {
        long exponent = n;
        if (exponent < 0) return 1.0 / power(x, -exponent);
        return power(x, exponent);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double x = input.nextDouble();
        int n = input.nextInt();
        double result = power(x, n);
        if (result == (long) result) System.out.println((long) result);
        else System.out.println(result);
    }
}
