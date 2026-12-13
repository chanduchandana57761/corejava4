import java.util.Scanner;

public class MaximumProductSubarray {
    public static long maximumProduct(int[] values) {
        if (values.length == 0) throw new IllegalArgumentException("Array must not be empty");
        long maxEnding = values[0];
        long minEnding = values[0];
        long answer = values[0];

        for (int i = 1; i < values.length; i++) {
            long value = values[i];
            if (value < 0) {
                long temp = maxEnding;
                maxEnding = minEnding;
                minEnding = temp;
            }
            maxEnding = Math.max(value, maxEnding * value);
            minEnding = Math.min(value, minEnding * value);
            answer = Math.max(answer, maxEnding);
        }
        return answer;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int[] values = new int[n];
        for (int i = 0; i < n; i++) values[i] = input.nextInt();
        System.out.println(maximumProduct(values));
    }
}
