import java.util.Arrays;
import java.util.Scanner;

public class ArrayRotation {
    public static void rotateRight(int[] values, int k) {
        if (values.length == 0) return;
        k %= values.length;
        if (k < 0) k += values.length;
        reverse(values, 0, values.length - 1);
        reverse(values, 0, k - 1);
        reverse(values, k, values.length - 1);
    }

    private static void reverse(int[] values, int left, int right) {
        while (left < right) {
            int temp = values[left];
            values[left++] = values[right];
            values[right--] = temp;
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int[] values = new int[n];
        for (int i = 0; i < n; i++) values[i] = input.nextInt();
        int k = input.nextInt();
        rotateRight(values, k);
        System.out.println(Arrays.toString(values));
    }
}
