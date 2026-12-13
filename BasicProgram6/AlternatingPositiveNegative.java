import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AlternatingPositiveNegative {
    public static int[] rearrange(int[] values) {
        List<Integer> positives = new ArrayList<>();
        List<Integer> negatives = new ArrayList<>();
        List<Integer> zeros = new ArrayList<>();
        for (int value : values) {
            if (value > 0) positives.add(value);
            else if (value < 0) negatives.add(value);
            else zeros.add(value);
        }

        int[] result = new int[values.length];
        int out = 0, p = 0, n = 0;
        while (p < positives.size() && n < negatives.size()) {
            result[out++] = positives.get(p++);
            result[out++] = negatives.get(n++);
        }
        while (p < positives.size()) result[out++] = positives.get(p++);
        while (n < negatives.size()) result[out++] = negatives.get(n++);
        while (!zeros.isEmpty()) result[out++] = zeros.remove(0);
        return result;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int[] values = new int[n];
        for (int i = 0; i < n; i++) values[i] = input.nextInt();
        System.out.println(java.util.Arrays.toString(rearrange(values)));
    }
}
