import java.util.Arrays;

class Q10_FindClosestPairToTarget {
    public static void main(String[] args) {
        int[] arr = {10, 22, 28, 29, 30, 40};
        int k = 54;

        Arrays.sort(arr);

        int left = 0;
        int right = arr.length - 1;
        int bestLeft = arr[left];
        int bestRight = arr[right];
        int minDiff = Integer.MAX_VALUE;

        while (left < right) {
            int sum = arr[left] + arr[right];
            int diff = Math.abs(sum - k);

            if (diff < minDiff) {
                minDiff = diff;
                bestLeft = arr[left];
                bestRight = arr[right];
            }

            if (sum < k) {
                left++;
            } else if (sum > k) {
                right--;
            } else {
                break;
            }
        }

        System.out.println(bestLeft + " + " + bestRight + " = " + (bestLeft + bestRight));
    }
}
