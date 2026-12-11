class MedianOfTwoSortedArrays {
    public static void main(String[] args) {
        int[] a = {1, 3};
        int[] b = {2};

        if (a.length > b.length) {
            int[] temp = a;
            a = b;
            b = temp;
        }

        int m = a.length;
        int n = b.length;
        int low = 0;
        int high = m;

        while (low <= high) {
            int cutA = (low + high) / 2;
            int cutB = (m + n + 1) / 2 - cutA;

            int leftA = (cutA == 0) ? Integer.MIN_VALUE : a[cutA - 1];
            int rightA = (cutA == m) ? Integer.MAX_VALUE : a[cutA];
            int leftB = (cutB == 0) ? Integer.MIN_VALUE : b[cutB - 1];
            int rightB = (cutB == n) ? Integer.MAX_VALUE : b[cutB];

            if (leftA <= rightB && leftB <= rightA) {
                if ((m + n) % 2 == 0) {
                    double median = ((double) Math.max(leftA, leftB)
                            + Math.min(rightA, rightB)) / 2;
                    System.out.println("Median: " + median);
                } else {
                    System.out.println("Median: " + Math.max(leftA, leftB));
                }
                return;
            } else if (leftA > rightB) {
                high = cutA - 1;
            } else {
                low = cutA + 1;
            }
        }

        System.out.println("Invalid sorted arrays");
    }
}
