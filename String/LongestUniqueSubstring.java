import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class LongestUniqueSubstring {
    public static int lengthOfLongestSubstring(String text) {
        Map<Character, Integer> lastSeen = new HashMap<>();
        int windowStart = 0;
        int longest = 0;
        for (int i = 0; i < text.length(); i++) {
            char character = text.charAt(i);
            if (lastSeen.containsKey(character)) {
                windowStart = Math.max(windowStart, lastSeen.get(character) + 1);
            }
            lastSeen.put(character, i);
            longest = Math.max(longest, i - windowStart + 1);
        }
        return longest;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println(lengthOfLongestSubstring(input.nextLine()));
    }
}
