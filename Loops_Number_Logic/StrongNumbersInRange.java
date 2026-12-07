import java.util.Scanner;

public class StrongNumbersInRange {
    static int factorial(int n) {
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    static boolean isStrong(int n) {
        int temp = n;
        int sum = 0;
        do {
            sum += factorial(temp % 10);
            temp /= 10;
        } while (temp > 0);
        return sum == n;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter start and end: ");
        int start = sc.nextInt();
        int end = sc.nextInt();

        for (int i = Math.max(0, start); i <= end; i++) {
            if (isStrong(i)) {
                System.out.print(i + " ");
            }
        }
        sc.close();
    }
}
