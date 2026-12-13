import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.Scanner;

public class NextGreaterElement {
    public static int[] findNextGreater(int[] values) {
        int[] result = new int[values.length];
        Arrays.fill(result, -1);
        Deque<Integer> indices = new ArrayDeque<>();
        for (int i = 0; i < values.length; i++) {
            while (!indices.isEmpty() && values[i] > values[indices.peek()]) {
                result[indices.pop()] = values[i];
            }
            indices.push(i);
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int[] values = new int[n];
        for (int i = 0; i < n; i++) values[i] = input.nextInt();
        System.out.println(Arrays.toString(findNextGreater(values)));
    }
}
