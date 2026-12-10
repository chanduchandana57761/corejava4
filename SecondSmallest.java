public class SecondSmallest {
    public static void main(String[] args) {
        int[] arr = {10, 5, 8, 3, 3, 20};
        int smallest = Integer.MAX_VALUE;
        int secondSmallest = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < smallest) {
                secondSmallest = smallest;
                smallest = arr[i];
            } else if (arr[i] < secondSmallest && arr[i] != smallest) {
                secondSmallest = arr[i];
            }
        }

        if (secondSmallest == Integer.MAX_VALUE) {
            System.out.println("There is no second-smallest distinct element.");
        } else {
            System.out.println("Second smallest element: " + secondSmallest);
        }
    }
}
