class KthLargestElement {
    public static void main(String[] args) {
        int[] arr = {7, 10, 4, 3, 20, 15};
        int k = 3;

        int target = arr.length - k;
        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {
            int pivot = arr[high];
            int position = low;

            for (int i = low; i < high; i++) {
                if (arr[i] < pivot) {
                    int temp = arr[i];
                    arr[i] = arr[position];
                    arr[position] = temp;
                    position++;
                }
            }

            int temp = arr[position];
            arr[position] = arr[high];
            arr[high] = temp;

            if (position == target) {
                System.out.println("Kth largest: " + arr[position]);
                return;
            } else if (position < target) {
                low = position + 1;
            } else {
                high = position - 1;
            }
        }
    }
}
