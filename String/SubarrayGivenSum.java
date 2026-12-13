import java.util.Arrays;
import java.util.Scanner;

public class SubarrayGivenSum {
    public static int[] findSubarray(int[] values, long target) {
        int start = 0;
        long sum = 0;
        for (int end = 0; end < values.length; end++) {
            sum += values[end];
            while (start <= end && sum > target) sum -= values[start++];
            if (sum == target && start <= end) return Arrays.copyOfRange(values, start, end + 1);
        }
        return new int[0];
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int count = input.nextInt();
        int[] values = new int[count];
        for (int i = 0; i < count; i++) values[i] = input.nextInt();
        long target = input.nextLong();
        int[] result = findSubarray(values, target);
        System.out.println(result.length == 0 ? "No subarray found" : Arrays.toString(result));
    }
}
