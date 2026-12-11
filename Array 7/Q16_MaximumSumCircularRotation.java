class Q16_MaximumSumCircularRotation {
    public static void main(String[] args) {
        int[] arr = {8, 3, 1, 2};
        int n = arr.length;

        int totalSum = 0;
        int currentValue = 0;

        for (int i = 0; i < n; i++) {
            totalSum += arr[i];
            currentValue += i * arr[i];
        }

        int maxValue = currentValue;

        for (int i = 1; i < n; i++) {
            currentValue = currentValue + totalSum - n * arr[n - i];
            if (currentValue > maxValue) {
                maxValue = currentValue;
            }
        }

        System.out.println("Maximum rotation sum: " + maxValue);
    }
}
