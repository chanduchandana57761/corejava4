import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class LongestEqualZeroOneSubarray {
    public static int longestLength(int[] values) {
        Map<Integer, Integer> firstIndex = new HashMap<>();
        firstIndex.put(0, -1);
        int balance = 0;
        int longest = 0;

        for (int i = 0; i < values.length; i++) {
            balance += values[i] == 0 ? -1 : 1;
            if (firstIndex.containsKey(balance)) {
                longest = Math.max(longest, i - firstIndex.get(balance));
            } else {
                firstIndex.put(balance, i);
            }
        }
        return longest;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int[] values = new int[n];
        for (int i = 0; i < n; i++) values[i] = input.nextInt();
        System.out.println(longestLength(values));
    }
}
