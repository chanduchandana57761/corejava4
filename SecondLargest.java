public class SecondLargest {
    public static void main(String[] args) {
        int[] arr = {10, 5, 8, 20, 20, 3};
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > largest) {
                secondLargest = largest;
                largest = arr[i];
            } else if (arr[i] > secondLargest && arr[i] != largest) {
                secondLargest = arr[i];
            }
        }

        if (secondLargest == Integer.MIN_VALUE) {
            System.out.println("There is no second-largest distinct element.");
        } else {
            System.out.println("Second largest element: " + secondLargest);
        }
    }
}
