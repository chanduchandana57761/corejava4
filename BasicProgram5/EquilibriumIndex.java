import java.util.Scanner;

public class EquilibriumIndex {
    public static int findEquilibriumIndex(int[] values) {
        long total = 0;
        for (int value : values) total += value;

        long leftSum = 0;
        for (int i = 0; i < values.length; i++) {
            long rightSum = total - leftSum - values[i];
            if (leftSum == rightSum) return i;
            leftSum += values[i];
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int[] values = new int[n];
        for (int i = 0; i < n; i++) values[i] = input.nextInt();
        System.out.println(findEquilibriumIndex(values));
    }
}
