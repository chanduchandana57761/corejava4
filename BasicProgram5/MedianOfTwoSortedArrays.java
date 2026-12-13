import java.util.Scanner;

public class MedianOfTwoSortedArrays {
    public static double findMedian(int[] first, int[] second) {
        if (first.length > second.length) return findMedian(second, first);
        if (first.length + second.length == 0) {
            throw new IllegalArgumentException("Arrays must not both be empty");
        }

        int m = first.length, n = second.length;
        int low = 0, high = m;
        while (low <= high) {
            int cutA = low + (high - low) / 2;
            int cutB = (m + n + 1) / 2 - cutA;

            int leftA = cutA == 0 ? Integer.MIN_VALUE : first[cutA - 1];
            int rightA = cutA == m ? Integer.MAX_VALUE : first[cutA];
            int leftB = cutB == 0 ? Integer.MIN_VALUE : second[cutB - 1];
            int rightB = cutB == n ? Integer.MAX_VALUE : second[cutB];

            if (leftA <= rightB && leftB <= rightA) {
                if ((m + n) % 2 == 1) return Math.max(leftA, leftB);
                return ((long) Math.max(leftA, leftB) + Math.min(rightA, rightB)) / 2.0;
            } else if (leftA > rightB) {
                high = cutA - 1;
            } else {
                low = cutA + 1;
            }
        }
        throw new IllegalArgumentException("Input arrays must be sorted");
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int m = input.nextInt();
        int[] first = new int[m];
        for (int i = 0; i < m; i++) first[i] = input.nextInt();
        int n = input.nextInt();
        int[] second = new int[n];
        for (int i = 0; i < n; i++) second[i] = input.nextInt();
        System.out.println(findMedian(first, second));
    }
}
