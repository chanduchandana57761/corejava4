public class PairWithMinimumDifference {
    public static void main(String[] args) {
        int[] arr = {8, 1, 5, 12, 3};
        int minDifference = Integer.MAX_VALUE;
        int firstValue = 0;
        int secondValue = 0;

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                int difference = Math.abs(arr[i] - arr[j]);
                if (difference < minDifference) {
                    minDifference = difference;
                    firstValue = arr[i];
                    secondValue = arr[j];
                }
            }
        }

        System.out.println("Pair: " + firstValue + " and " + secondValue);
        System.out.println("Minimum difference: " + minDifference);
    }
}
