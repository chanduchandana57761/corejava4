import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class CharacterFrequency {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String text = input.nextLine();
        Map<Character, Integer> counts = new LinkedHashMap<>();
        for (char character : text.toCharArray()) {
            counts.put(character, counts.getOrDefault(character, 0) + 1);
        }
        StringBuilder output = new StringBuilder();
        for (Map.Entry<Character, Integer> entry : counts.entrySet()) {
            if (output.length() > 0) output.append(", ");
            output.append(entry.getKey()).append('=').append(entry.getValue());
        }
        System.out.println(output);
    }
}
