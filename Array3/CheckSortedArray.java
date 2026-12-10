public class CheckSortedArray {
    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 4, 5};
        int sorted = 1;

        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                sorted = 0;
                break;
            }
        }

        if (sorted == 1) {
            System.out.println("Array is sorted in ascending order.");
        } else {
            System.out.println("Array is not sorted in ascending order.");
        }
    }
}
