class Q12_MinimumNumberOfJumps {
    public static void main(String[] args) {
        int[] arr = {2, 3, 1, 1, 4};

        if (arr.length <= 1) {
            System.out.println("Minimum jumps: 0");
            return;
        }

        if (arr[0] == 0) {
            System.out.println("Last index cannot be reached");
            return;
        }

        int jumps = 1;
        int maxReach = arr[0];
        int steps = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (i == arr.length - 1) {
                System.out.println("Minimum jumps: " + jumps);
                return;
            }

            maxReach = Math.max(maxReach, i + arr[i]);
            steps--;

            if (steps == 0) {
                jumps++;

                if (i >= maxReach) {
                    System.out.println("Last index cannot be reached");
                    return;
                }

                steps = maxReach - i;
            }
        }
    }
}
