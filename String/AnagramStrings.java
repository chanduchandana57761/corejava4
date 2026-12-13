import java.util.Arrays;
import java.util.Scanner;

public class AnagramStrings {
    private static String normalize(String text) {
        return text.replaceAll("\\s+", "").toLowerCase();
    }

    public static boolean areAnagrams(String first, String second) {
        char[] a = normalize(first).toCharArray();
        char[] b = normalize(second).toCharArray();
        if (a.length != b.length) return false;
        Arrays.sort(a);
        Arrays.sort(b);
        return Arrays.equals(a, b);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String first = input.nextLine();
        String second = input.nextLine();
        System.out.println(areAnagrams(first, second) ? "Anagram" : "Not Anagram");
    }
}
