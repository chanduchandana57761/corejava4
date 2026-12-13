import java.util.Scanner;

public class GcdLcm {
    private static long gcd(long a, long b) {
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0) {
            long remainder = a % b;
            a = b;
            b = remainder;
        }
        return a;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        long a = input.nextLong();
        long b = input.nextLong();
        long gcd = gcd(a, b);
        long lcm = (a == 0 || b == 0) ? 0 : Math.abs((a / gcd) * b);
        System.out.println("GCD: " + gcd);
        System.out.println("LCM: " + lcm);
    }
}
