import java.util.Arrays;
import java.util.Scanner;

public class Sort012 {
    public static void sort(int[] values) {
        int low = 0, mid = 0, high = values.length - 1;
        while (mid <= high) {
            if (values[mid] == 0) swap(values, low++, mid++);
            else if (values[mid] == 1) mid++;
            else if (values[mid] == 2) swap(values, mid, high--);
            else throw new IllegalArgumentException("Array may contain only 0, 1, and 2");
        }
    }

    private static void swap(int[] values, int a, int b) {
        int temp = values[a]; values[a] = values[b]; values[b] = temp;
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
