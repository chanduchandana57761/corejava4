public class RearrangePositiveNegative {
    public static void main(String[] args) {
        int[] arr = {1, 2, -3, -4, 5, -6, 7};
        int[] positive = new int[arr.length];
        int[] negative = new int[arr.length];
        int positiveCount = 0;
        int negativeCount = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] >= 0) {
                positive[positiveCount] = arr[i];
                positiveCount++;
            } else {
                negative[negativeCount] = arr[i];
                negativeCount++;
            }
        }

        int p = 0;
        int n = 0;
        int index = 0;

        while (p < positiveCount && n < negativeCount) {
            arr[index] = positive[p];
            index++;
            p++;
            arr[index] = negative[n];
            index++;
            n++;
        }

        while (p < positiveCount) {
            arr[index] = positive[p];
            index++;
            p++;
        }
        while (n < negativeCount) {
            arr[index] = negative[n];
            index++;
            n++;
        }

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
