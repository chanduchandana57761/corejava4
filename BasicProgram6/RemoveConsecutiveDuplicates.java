import java.util.Scanner;

public class RemoveConsecutiveDuplicates {
    public static String removeConsecutiveDuplicates(String text) {
        if (text.isEmpty()) return text;
        StringBuilder result = new StringBuilder();
        result.append(text.charAt(0));
        for (int i = 1; i < text.length(); i++) {
            if (text.charAt(i) != text.charAt(i - 1)) result.append(text.charAt(i));
        }
        return result.toString();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println(removeConsecutiveDuplicates(input.nextLine()));
    }
}
