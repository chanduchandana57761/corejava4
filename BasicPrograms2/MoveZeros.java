import java.util.Arrays;
import java.util.Scanner;

public class MoveZeros {
    public static void moveZerosToEnd(int[] values) {
        int nextNonZero = 0;
        for (int value : values) {
            if (value != 0) values[nextNonZero++] = value;
        }
        while (nextNonZero < values.length) values[nextNonZero++] = 0;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int[] values = new int[n];
        for (int i = 0; i < n; i++) values[i] = input.nextInt();
        moveZerosToEnd(values);
        System.out.println(Arrays.toString(values));
    }
}
