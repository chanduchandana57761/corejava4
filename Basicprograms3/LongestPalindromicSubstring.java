import java.util.Scanner;

public class LongestPalindromicSubstring {
    public static String longestPalindrome(String text) {
        if (text.isEmpty()) return "";
        int bestStart = 0, bestLength = 1;
        for (int center = 0; center < text.length(); center++) {
            int[] odd = expand(text, center, center);
            int[] even = expand(text, center, center + 1);
            if (odd[1] > bestLength) { bestStart = odd[0]; bestLength = odd[1]; }
            if (even[1] > bestLength) { bestStart = even[0]; bestLength = even[1]; }
        }
        return text.substring(bestStart, bestStart + bestLength);
    }

    private static int[] expand(String text, int left, int right) {
        while (left >= 0 && right < text.length() && text.charAt(left) == text.charAt(right)) {
            left--;
            right++;
        }
        return new int[]{left + 1, right - left - 1};
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println(longestPalindrome(input.nextLine()));
    }
}
