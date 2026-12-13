import java.util.Scanner;

public class MissingNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt(); // Numbers are from 1 to n; one number is missing.
        long expectedSum = (long) n * (n + 1) / 2;
        long actualSum = 0;
        for (int i = 0; i < n - 1; i++) actualSum += input.nextInt();
        System.out.println(expectedSum - actualSum);
    }
}
