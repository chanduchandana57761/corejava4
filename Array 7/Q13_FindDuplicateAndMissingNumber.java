class Q13_FindDuplicateAndMissingNumber {
    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 4, 5};
        int n = arr.length;
        int[] count = new int[n + 1];

        for (int i = 0; i < arr.length; i++) {
            count[arr[i]]++;
        }

        int duplicate = -1;
        int missing = -1;

        for (int i = 1; i <= n; i++) {
            if (count[i] == 2) {
                duplicate = i;
            } else if (count[i] == 0) {
                missing = i;
            }
        }

        System.out.println("Duplicate: " + duplicate);
        System.out.println("Missing: " + missing);
    }
}
