public class FindDuplicateElement {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 4, 1, 5, 3};

        System.out.print("Duplicate elements: ");
        for (int i = 0; i < arr.length; i++) {
            int appearedBefore = 0;
            for (int j = 0; j < i; j++) {
                if (arr[i] == arr[j]) {
                    appearedBefore = 1;
                    break;
                }
            }

            if (appearedBefore == 0) {
                int count = 0;
                for (int j = 0; j < arr.length; j++) {
                    if (arr[i] == arr[j]) {
                        count++;
                    }
                }
                if (count > 1) {
                    System.out.print(arr[i] + " ");
                }
            }
        }
    }
}
