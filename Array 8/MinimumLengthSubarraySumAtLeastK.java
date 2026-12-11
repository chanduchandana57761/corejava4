class MinimumLengthSubarraySumAtLeastK {
    public static void main(String[] args) {
        int[] arr = {2, 3, 1, 2, 4, 3};
        int k = 7;

        int left = 0;
        int sum = 0;
        int minLength = arr.length + 1;

        for (int right = 0; right < arr.length; right++) {
            sum += arr[right];

            while (sum >= k) {
                minLength = Math.min(minLength, right - left + 1);
                sum -= arr[left];
                left++;
            }
        }

        if (minLength == arr.length + 1) {
            System.out.println("No subarray found");
        } else {
            System.out.println("Minimum length: " + minLength);
        }
    }
}
