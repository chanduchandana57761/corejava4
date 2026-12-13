import java.util.Scanner;

public class SearchRotatedArray {
    public static int search(int[] values, int target) {
        int left = 0, right = values.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (values[mid] == target) return mid;

            if (values[left] <= values[mid]) {
                if (values[left] <= target && target < values[mid]) right = mid - 1;
                else left = mid + 1;
            } else {
                if (values[mid] < target && target <= values[right]) left = mid + 1;
                else right = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int[] values = new int[n];
        for (int i = 0; i < n; i++) values[i] = input.nextInt();
        int target = input.nextInt();
        System.out.println(search(values, target));
    }
}
