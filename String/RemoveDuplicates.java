import java.util.Arrays;
import java.util.Scanner;

public class RemoveDuplicates {
    public static int removeDuplicates(int[] values) {
        int uniqueCount = 0;
        for (int value : values) {
            boolean alreadyPresent = false;
            for (int i = 0; i < uniqueCount; i++) {
                if (values[i] == value) {
                    alreadyPresent = true;
                    break;
                }
            }
            if (!alreadyPresent) values[uniqueCount++] = value;
        }
        return uniqueCount;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int count = input.nextInt();
        int[] values = new int[count];
        for (int i = 0; i < count; i++) values[i] = input.nextInt();
        int uniqueCount = removeDuplicates(values);
        System.out.println(Arrays.toString(Arrays.copyOf(values, uniqueCount)));
    }
}
