import java.util.Scanner;

public class PrimeNumbers {
    private static boolean isPrime(int number) {
        if (number < 2) return false;
        for (int divisor = 2; divisor <= number / divisor; divisor++) {
            if (number % divisor == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int start = input.nextInt();
        int end = input.nextInt();
        StringBuilder output = new StringBuilder();
        for (int number = Math.max(2, start); number <= end; number++) {
            if (isPrime(number)) {
                if (output.length() > 0) output.append(' ');
                output.append(number);
            }
        }
        System.out.println(output);
    }
}
