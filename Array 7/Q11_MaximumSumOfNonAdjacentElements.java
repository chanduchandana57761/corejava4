class Q11_MaximumSumOfNonAdjacentElements {
    public static void main(String[] args) {
        int[] arr = {3, 2, 7, 10};

        int include = 0;
        int exclude = 0;

        for (int i = 0; i < arr.length; i++) {
            int newInclude = exclude + arr[i];
            int newExclude = Math.max(include, exclude);

            include = newInclude;
            exclude = newExclude;
        }

        System.out.println("Maximum sum: " + Math.max(include, exclude));
    }
}
