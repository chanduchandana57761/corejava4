import java.util.Arrays;
import java.util.Scanner;

public class LongestIncreasingSubsequence {
    public static int lengthOfLIS(int[] values) {
        int[] tails = new int[values.length];
        int size = 0;
        for (int value : values) {
            int left = 0, right = size;
            while (left < right) {
                int mid = left + (right - left) / 2;
                if (tails[mid] < value) left = mid + 1;
                else right = mid;
            }
            tails[left] = value;
            if (left == size) size++;
        }
        return size;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int[] values = new int[n];
        for (int i = 0; i < n; i++) values[i] = input.nextInt();
        System.out.println(lengthOfLIS(values));
    }
}
