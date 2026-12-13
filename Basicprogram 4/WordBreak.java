import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class WordBreak {
    public static boolean canBreak(String text, Set<String> dictionary) {
        boolean[] possible = new boolean[text.length() + 1];
        possible[0] = true;
        for (int end = 1; end <= text.length(); end++) {
            for (int start = 0; start < end; start++) {
                if (possible[start] && dictionary.contains(text.substring(start, end))) {
                    possible[end] = true;
                    break;
                }
            }
        }
        return possible[text.length()];
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String text = input.next();
        int count = input.nextInt();
        Set<String> dictionary = new HashSet<>();
        for (int i = 0; i < count; i++) dictionary.add(input.next());
        System.out.println(canBreak(text, dictionary));
    }
}
