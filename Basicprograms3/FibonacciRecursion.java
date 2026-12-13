import java.util.Scanner;

public class FibonacciRecursion {
    private static long fibonacci(int n) {
        if (n <= 1) return n;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int terms = input.nextInt();
        for (int i = 0; i < terms; i++) {
            if (i > 0) System.out.print(" ");
            System.out.print(fibonacci(i));
        }
        System.out.println();
    }
}
