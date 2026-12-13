import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class TwoSum {
    public static int[] findTwoSum(int[] values, int target) {
        Map<Integer, Integer> indexByValue = new HashMap<>();
        for (int i = 0; i < values.length; i++) {
            int needed = target - values[i];
            if (indexByValue.containsKey(needed)) {
                return new int[]{indexByValue.get(needed), i};
            }
            indexByValue.put(values[i], i);
        }
        return new int[0];
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int[] values = new int[n];
        for (int i = 0; i < n; i++) values[i] = input.nextInt();
        int target = input.nextInt();
        int[] indices = findTwoSum(values, target);
        System.out.println(indices.length == 0 ? "No solution" : java.util.Arrays.toString(indices));
    }
}
