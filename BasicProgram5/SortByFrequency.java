import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class SortByFrequency {
    public static void sort(int[] values) {
        Map<Integer, Integer> frequency = new HashMap<>();
        for (int value : values) frequency.put(value, frequency.getOrDefault(value, 0) + 1);

        Integer[] boxed = new Integer[values.length];
        for (int i = 0; i < values.length; i++) boxed[i] = values[i];
        Arrays.sort(boxed, (a, b) -> {
            int byFrequency = Integer.compare(frequency.get(a), frequency.get(b));
            return byFrequency != 0 ? byFrequency : Integer.compare(a, b);
        });
        for (int i = 0; i < values.length; i++) values[i] = boxed[i];
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int[] values = new int[n];
        for (int i = 0; i < n; i++) values[i] = input.nextInt();
        sort(values);
        System.out.println(Arrays.toString(values));
    }
}
