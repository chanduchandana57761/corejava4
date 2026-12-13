import java.util.Scanner;

public class PerfectNumber {
    public static boolean isPerfect(int number) {
        if (number <= 1) return false;
        long sum = 1;
        for (int divisor = 2; divisor <= number / divisor; divisor++) {
            if (number % divisor == 0) {
                sum += divisor;
                int pairedDivisor = number / divisor;
                if (pairedDivisor != divisor) sum += pairedDivisor;
            }
        }
        return sum == number;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();
        System.out.println(isPerfect(number) ? "Perfect Number" : "Not Perfect Number");
    }
}
