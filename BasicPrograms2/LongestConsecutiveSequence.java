import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class LongestConsecutiveSequence {
    public static int longestConsecutive(int[] values) {
        Set<Integer> numbers = new HashSet<>();
        for (int value : values) numbers.add(value);
        int longest = 0;
        for (int value : numbers) {
            if (value == Integer.MIN_VALUE || !numbers.contains(value - 1)) {
                int length = 1;
                int next = value;
                while (next != Integer.MAX_VALUE && numbers.contains(next + 1)) {
                    next++;
                    length++;
                }
                longest = Math.max(longest, length);
            }
        }
        return longest;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int[] values = new int[n];
        for (int i = 0; i < n; i++) values[i] = input.nextInt();
        System.out.println(longestConsecutive(values));
    }
}
