class MaximumSumRectangle {
    public static void main(String[] args) {
        int[][] matrix = {
            {1, 2, -1},
            {-3, 4, 5},
            {2, -1, 5}
        };

        int rows = matrix.length;
        int cols = matrix[0].length;
        int maxSum = Integer.MIN_VALUE;

        for (int left = 0; left < cols; left++) {
            int[] temp = new int[rows];

            for (int right = left; right < cols; right++) {
                for (int r = 0; r < rows; r++) {
                    temp[r] += matrix[r][right];
                }

                int current = temp[0];
                int best = temp[0];

                for (int r = 1; r < rows; r++) {
                    current = Math.max(temp[r], current + temp[r]);
                    best = Math.max(best, current);
                }

                maxSum = Math.max(maxSum, best);
            }
        }

        System.out.println("Maximum rectangle sum: " + maxSum);
    }
}
