import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MostFrequentWord {
    public static String mostFrequentWord(String sentence) {
        Map<String, Integer> counts = new HashMap<>();
        Matcher matcher = Pattern.compile("[\\p{L}\\p{N}]+").matcher(sentence.toLowerCase());
        while (matcher.find()) {
            String word = matcher.group();
            counts.put(word, counts.getOrDefault(word, 0) + 1);
        }

        String best = "";
        int bestCount = 0;
        for (Map.Entry<String, Integer> entry : counts.entrySet()) {
            if (entry.getValue() > bestCount ||
                (entry.getValue() == bestCount && entry.getKey().compareTo(best) < 0)) {
                best = entry.getKey();
                bestCount = entry.getValue();
            }
        }
        return best;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println(mostFrequentWord(input.nextLine()));
    }
}
