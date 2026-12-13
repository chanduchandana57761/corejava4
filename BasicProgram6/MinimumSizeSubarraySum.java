import java.util.Scanner;

public class MinimumSizeSubarraySum {
    public static int minimumLength(int[] values, long target) {
        int start = 0;
        int minimum = Integer.MAX_VALUE;
        long sum = 0;

        for (int end = 0; end < values.length; end++) {
            sum += values[end];
            while (sum >= target) {
                minimum = Math.min(minimum, end - start + 1);
                sum -= values[start++];
            }
        }
        return minimum == Integer.MAX_VALUE ? 0 : minimum;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int[] values = new int[n];
        for (int i = 0; i < n; i++) values[i] = input.nextInt();
        long target = input.nextLong();
        System.out.println(minimumLength(values, target));
    }
}
