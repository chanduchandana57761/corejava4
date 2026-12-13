import java.util.Scanner;

public class StringCompression {
    public static String compress(String text) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < text.length();) {
            char current = text.charAt(i);
            int end = i + 1;
            while (end < text.length() && text.charAt(end) == current) end++;
            result.append(current).append(end - i);
            i = end;
        }
        return result.toString();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println(compress(input.nextLine()));
    }
}
