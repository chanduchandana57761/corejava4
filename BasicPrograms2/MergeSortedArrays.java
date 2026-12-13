import java.util.Arrays;
import java.util.Scanner;

public class MergeSortedArrays {
    public static int[] merge(int[] first, int[] second) {
        int[] result = new int[first.length + second.length];
        int i = 0, j = 0, k = 0;
        while (i < first.length && j < second.length) {
            if (first[i] <= second[j]) result[k++] = first[i++];
            else result[k++] = second[j++];
        }
        while (i < first.length) result[k++] = first[i++];
        while (j < second.length) result[k++] = second[j++];
        return result;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int[] first = new int[n];
        for (int i = 0; i < n; i++) first[i] = input.nextInt();
        int m = input.nextInt();
        int[] second = new int[m];
        for (int i = 0; i < m; i++) second[i] = input.nextInt();
        System.out.println(Arrays.toString(merge(first, second)));
    }
}
