import java.util.Scanner;

public class MaximumSubarraySum {
    public static int maximumSubarraySum(int[] values) {
        if (values.length == 0) throw new IllegalArgumentException("Array must not be empty");
        int currentSum = values[0];
        int maximumSum = values[0];
        for (int i = 1; i < values.length; i++) {
            currentSum = Math.max(values[i], currentSum + values[i]);
            maximumSum = Math.max(maximumSum, currentSum);
        }
        return maximumSum;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int[] values = new int[n];
        for (int i = 0; i < n; i++) values[i] = input.nextInt();
        System.out.println(maximumSubarraySum(values));
    }
}
